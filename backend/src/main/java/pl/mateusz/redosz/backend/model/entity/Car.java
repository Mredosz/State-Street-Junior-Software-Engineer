package pl.mateusz.redosz.backend.model.entity;

import jakarta.persistence.*;
import lombok.*;
import pl.mateusz.redosz.backend.model.type.CarType;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String make;
    private String model;
    private CarType type;
    private String img;
    private BigDecimal dailyRate;
    private Integer year;
    private Integer mileage;

    @Column(unique = true)
    private String plate;
}
