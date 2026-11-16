package pl.mateusz.redosz.backend.model.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
public record ReservationResponseDto(Long id,
                                     CarDto carDto,
                                     CustomerDto customer,
                                     LocalDate startDate,
                                     LocalDate endDate,
                                     BigDecimal totalCost) {
}
