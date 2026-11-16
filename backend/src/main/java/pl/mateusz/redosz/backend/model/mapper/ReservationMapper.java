package pl.mateusz.redosz.backend.model.mapper;

import pl.mateusz.redosz.backend.model.dto.ReservationRequestDto;
import pl.mateusz.redosz.backend.model.dto.ReservationResponseDto;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.entity.Customer;
import pl.mateusz.redosz.backend.model.entity.Reservation;

import java.math.BigDecimal;

public class ReservationMapper {
    private ReservationMapper() {
        /* This utility class should not be instantiated */
    }

    public static ReservationResponseDto toDto(Reservation reservation){
        return ReservationResponseDto.builder()
                .id(reservation.getId())
                .carDto(CarMapper.toDto(reservation.getCar()))
                .customer(CustomerMapper.toDto(reservation.getCustomer()))
                .startDate(reservation.getStartDate())
                .endDate(reservation.getEndDate())
                .totalCost(reservation.getTotalCost())
                .build();
    }

    public static Reservation toEntity(ReservationRequestDto reservationRequestDto, Car car, Customer customer, BigDecimal totalCost){
        return Reservation.builder()
                .startDate(reservationRequestDto.startDate())
                .endDate(reservationRequestDto.endDate())
                .car(car)
                .customer(customer)
                .totalCost(totalCost)
                .build();
    }
}
