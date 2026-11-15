package pl.mateusz.redosz.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.mateusz.redosz.backend.model.dto.ReservationDto;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.mapper.ReservationMapper;
import pl.mateusz.redosz.backend.repository.CarRepository;
import pl.mateusz.redosz.backend.repository.ReservationRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final CarRepository carRepository;
    private final CustomerService customerService;

    public void makeReservation(ReservationDto reservationDto){
        var carFromDb = carRepository.findById(reservationDto.carId()).orElseThrow(() -> new IllegalArgumentException("Car not found"));

        var isCollision = reservationRepository.existsByCarIdAndStartDateTimeLessThanAndEndDateTimeGreaterThan(
                reservationDto.carId(),
                reservationDto.endDateTime(),
                reservationDto.startDateTime()
        );

        if (isCollision) {
            throw new IllegalArgumentException("Reservation conflicts with an existing reservation");
        }

        var customer = customerService.findOrCreate(reservationDto.customer());

        var totalCost = calculateTotalCost(reservationDto, carFromDb);

        var mappedReservation = ReservationMapper.toEntity(reservationDto, carFromDb, customer, totalCost);

        reservationRepository.save(mappedReservation);
    }

    public List<ReservationDto> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(ReservationMapper::toDto)
                .toList();
    }

    private BigDecimal calculateTotalCost(ReservationDto reservationDto, Car car) {
        var daysNumber = reservationDto.endDateTime().compareTo(reservationDto.startDateTime());
        return car.getDailyRate().multiply(new BigDecimal(daysNumber));
    }
}
