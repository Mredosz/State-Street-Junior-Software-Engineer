package pl.mateusz.redosz.backend.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import pl.mateusz.redosz.backend.model.type.CarType;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String make;
    private String model;
    private CarType carType;
    private BigDecimal cost;
    private Integer year;
    private Integer millage;

    @Column(unique = true)
    private String plate;
}
