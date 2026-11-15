package pl.mateusz.redosz.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.mateusz.redosz.backend.model.dto.ReservationDto;
import pl.mateusz.redosz.backend.model.mapper.ReservationMapper;
import pl.mateusz.redosz.backend.repository.CarRepository;
import pl.mateusz.redosz.backend.repository.ReservationRepository;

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

        var mappedReservation = ReservationMapper.toEntity(reservationDto, carFromDb, customer);

        reservationRepository.save(mappedReservation);
    }
}
