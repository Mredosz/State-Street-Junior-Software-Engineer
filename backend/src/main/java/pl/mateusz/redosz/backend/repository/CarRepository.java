package pl.mateusz.redosz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.mateusz.redosz.backend.model.entity.Car;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
}
