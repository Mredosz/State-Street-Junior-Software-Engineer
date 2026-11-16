package pl.mateusz.redosz.backend.model.dto;

import lombok.Builder;
import pl.mateusz.redosz.backend.model.type.CarType;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
public record ReservationRequestDto(CarType carType,
                                    CustomerDto customer,
                                    LocalDate startDate,
                                    LocalDate endDate,
                                    BigDecimal totalCost) {
}
