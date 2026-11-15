package pl.mateusz.redosz.backend.model.mapper;

import pl.mateusz.redosz.backend.model.dto.CustomerDto;
import pl.mateusz.redosz.backend.model.dto.ReservationDto;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.entity.Customer;
import pl.mateusz.redosz.backend.model.entity.Reservation;

public class ReservationMapper {
    private ReservationMapper() {
        /* This utility class should not be instantiated */
    }

    public static ReservationDto toDto(Reservation reservation, Long carId, CustomerDto customerDto){
        return ReservationDto.builder()
                .carId(carId)
                .customer(customerDto)
                .startDateTime(reservation.getStartDateTime())
                .endDateTime(reservation.getEndDateTime())
                .build();
    }

    public static Reservation toEntity(ReservationDto reservationDto, Car car, Customer customer){
        return Reservation.builder()
                .startDateTime(reservationDto.startDateTime())
                .endDateTime(reservationDto.endDateTime())
                .car(car)
                .customer(customer)
                .build();
    }
}
