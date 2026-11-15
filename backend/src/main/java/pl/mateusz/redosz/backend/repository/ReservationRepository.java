package pl.mateusz.redosz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.mateusz.redosz.backend.model.entity.Reservation;

import java.time.LocalDateTime;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    boolean existsByCarIdAndStartDateTimeLessThanAndEndDateTimeGreaterThan(
            Long carId,
            LocalDateTime endDateTime,
            LocalDateTime startDateTime
    );
}
