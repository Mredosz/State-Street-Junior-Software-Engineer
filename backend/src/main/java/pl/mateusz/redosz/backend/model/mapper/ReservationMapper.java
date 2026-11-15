package pl.mateusz.redosz.backend.model.mapper;

import pl.mateusz.redosz.backend.model.dto.ReservationDto;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.entity.Customer;
import pl.mateusz.redosz.backend.model.entity.Reservation;

import java.math.BigDecimal;

public class ReservationMapper {
    private ReservationMapper() {
        /* This utility class should not be instantiated */
    }

    public static ReservationDto toDto(Reservation reservation){
        return ReservationDto.builder()
                .carId(reservation.getCar().getId())
                .customer(CustomerMapper.toDto(reservation.getCustomer()))
                .startDateTime(reservation.getStartDateTime())
                .endDateTime(reservation.getEndDateTime())
                .totalCost(reservation.getTotalCost())
                .build();
    }

    public static Reservation toEntity(ReservationDto reservationDto, Car car, Customer customer, BigDecimal totalCost){
        return Reservation.builder()
                .startDateTime(reservationDto.startDateTime())
                .endDateTime(reservationDto.endDateTime())
                .car(car)
                .customer(customer)
                .totalCost(totalCost)
                .build();
    }
}
