package pl.mateusz.redosz.backend.model.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ReservationDto(Long carId,
                             CustomerDto customer,
                             LocalDateTime startDateTime,
                             LocalDateTime endDateTime) {
}
