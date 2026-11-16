package pl.mateusz.redosz.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.mateusz.redosz.backend.model.dto.ReservationRequestDto;
import pl.mateusz.redosz.backend.model.dto.ReservationResponseDto;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.mapper.ReservationMapper;
import pl.mateusz.redosz.backend.repository.CarRepository;
import pl.mateusz.redosz.backend.repository.ReservationRepository;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final CarRepository carRepository;
    private final CustomerService customerService;

    public void makeReservation(ReservationRequestDto reservationRequestDto) {
        var carsFromDb = carRepository.findAllByType(reservationRequestDto.carType());

        var availableCar = getAvailableCar(reservationRequestDto, carsFromDb);

        var customer = customerService.findOrCreate(reservationRequestDto.customer());

        var totalCost = calculateTotalCost(reservationRequestDto, availableCar);

        var mappedReservation = ReservationMapper.toEntity(reservationRequestDto, availableCar, customer, totalCost);

        reservationRepository.save(mappedReservation);
    }

    public List<ReservationResponseDto> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(ReservationMapper::toDto)
                .toList();
    }

    private BigDecimal calculateTotalCost(ReservationRequestDto reservationRequestDto, Car car) {
        var daysNumber = ChronoUnit.DAYS.between(reservationRequestDto.startDate(), reservationRequestDto.endDate());
        return car.getDailyRate().multiply(new BigDecimal(daysNumber));
    }

    private Car getAvailableCar(ReservationRequestDto reservationRequestDto, List<Car> cars) {
        for (var car : cars) {
            var isCollision = reservationRepository.existsByCarIdAndStartDateLessThanAndEndDateGreaterThan(
                    car.getId(),
                    reservationRequestDto.endDate(),
                    reservationRequestDto.startDate()
            );

            if (!isCollision) {
                return car;
            }
        }

        throw new IllegalArgumentException("No available cars of this type");
    }
}
