package pl.mateusz.redosz.backend.model.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record ReservationDto(Long carId,
                             CustomerDto customer,
                             LocalDateTime startDateTime,
                             LocalDateTime endDateTime,
                             BigDecimal totalCost) {
}
