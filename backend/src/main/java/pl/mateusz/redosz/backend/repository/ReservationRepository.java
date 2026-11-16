package pl.mateusz.redosz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.mateusz.redosz.backend.model.entity.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    boolean existsByCarIdAndStartDateLessThanAndEndDateGreaterThan(
            Long carId,
            LocalDate endDate,
            LocalDate startDate
    );

    List<Reservation> findAllByCustomerPhoneNumber(String phoneNumber);

    List<Reservation> findAllByStartDateLessThanAndEndDateGreaterThan(
            LocalDate endDate,
            LocalDate startDate
    );
}
