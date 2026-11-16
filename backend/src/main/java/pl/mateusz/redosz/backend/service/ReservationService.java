package pl.mateusz.redosz.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.mateusz.redosz.backend.exception.CustomerUnderageException;
import pl.mateusz.redosz.backend.exception.InvalidReservationDateException;
import pl.mateusz.redosz.backend.exception.NoAvailableCarException;
import pl.mateusz.redosz.backend.model.dto.CustomerDto;
import pl.mateusz.redosz.backend.model.dto.ReservationRequestDto;
import pl.mateusz.redosz.backend.model.dto.ReservationResponseDto;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.mapper.ReservationMapper;
import pl.mateusz.redosz.backend.repository.CarRepository;
import pl.mateusz.redosz.backend.repository.ReservationRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static pl.mateusz.redosz.backend.util.PhoneNumberUtils.getPhoneSuffix;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final CarRepository carRepository;
    private final CustomerService customerService;

    public void makeReservation(ReservationRequestDto requestDto) {
        validateCustomerAge(requestDto.customer());
        validateReservationDates(requestDto);

        var carsFromDb = carRepository.findAllByType(requestDto.carType());

        var availableCar = getAvailableCar(requestDto, carsFromDb);

        var customer = customerService.findOrCreate(requestDto.customer());

        var totalCost = calculateTotalCost(requestDto, availableCar);

        var mappedReservation = ReservationMapper.toEntity(requestDto, availableCar, customer, totalCost);

        reservationRepository.save(mappedReservation);
    }

    public List<ReservationResponseDto> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(ReservationMapper::toDto)
                .toList();
    }

    public List<ReservationResponseDto> getAllReservationsByCustomer(String phoneNumber) {
        return reservationRepository.findAllByCustomerPhoneNumber(getPhoneSuffix(phoneNumber))
                .stream()
                .map(ReservationMapper::toDto)
                .toList();
    }

    public List<ReservationResponseDto> getAllReservationsByDateRange(LocalDate endDate, LocalDate startDate){
        return reservationRepository.findAllByStartDateLessThanAndEndDateGreaterThan(endDate, startDate)
                .stream()
                .map(ReservationMapper::toDto)
                .toList();
    }

    private BigDecimal calculateTotalCost(ReservationRequestDto requestDto, Car car) {
        var daysNumber = ChronoUnit.DAYS.between(requestDto.startDate(), requestDto.endDate());
        return car.getDailyRate().multiply(BigDecimal.valueOf(daysNumber));
    }

    private Car getAvailableCar(ReservationRequestDto requestDto, List<Car> cars) {
        for (var car : cars) {
            var isCollision = reservationRepository.existsByCarIdAndStartDateLessThanAndEndDateGreaterThan(
                    car.getId(),
                    requestDto.endDate(),
                    requestDto.startDate()
            );

            if (!isCollision) {
                return car;
            }
        }

        throw new NoAvailableCarException("No available cars of this type");
    }

    private void validateCustomerAge(CustomerDto c){
        var isAdult = ChronoUnit.YEARS.between(c.birthday(), LocalDate.now(ZoneId.systemDefault())) >= 18;

        if (!isAdult) {
            throw new CustomerUnderageException("Client must be at least 18 years old");
        }
    }

    private void validateReservationDates(ReservationRequestDto requestDto) {
        if (requestDto.startDate() == null || requestDto.endDate() == null) {
            throw new InvalidReservationDateException("Reservation dates cannot be null");
        }

        if (!requestDto.endDate().isAfter(requestDto.startDate())) {
            throw new InvalidReservationDateException("End date must be after start date");
        }

        if (requestDto.startDate().isBefore(LocalDate.now(ZoneId.systemDefault()))) {
            throw new InvalidReservationDateException("Start date cannot be in the past");
        }
    }
}
