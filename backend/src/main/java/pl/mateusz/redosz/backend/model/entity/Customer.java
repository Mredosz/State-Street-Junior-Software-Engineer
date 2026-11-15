package pl.mateusz.redosz.backend.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @EqualsAndHashCode.Include
    private String name;

    @EqualsAndHashCode.Include
    private String surname;

    @EqualsAndHashCode.Include
    private String email;

    @Column(unique = true)
    @EqualsAndHashCode.Include
    private String phoneNumber;

    @EqualsAndHashCode.Include
    private LocalDate birthday;

    @ToString.Exclude
    @OneToMany(mappedBy = "customer")
    private List<Reservation> reservations;
}
