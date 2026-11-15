package pl.mateusz.redosz.backend.model.mapper;

import pl.mateusz.redosz.backend.model.dto.CustomerDto;
import pl.mateusz.redosz.backend.model.dto.ReservationDto;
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
}
