package pl.mateusz.redosz.backend.model.dto;

import lombok.Builder;
import pl.mateusz.redosz.backend.model.type.CarType;

import java.math.BigDecimal;

@Builder
public record CarDto(Long id,
                     String make,
                     String model,
                     CarType carType,
                     BigDecimal dailyRate) {
}
