package pl.mateusz.redosz.backend.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private String email;
    @Column(unique = true)
    private String phoneNumber;
    private LocalDate birthday;
    @OneToMany(mappedBy = "customer")
    private List<Reservation> reservations;
}
