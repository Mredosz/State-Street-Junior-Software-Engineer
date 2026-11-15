package pl.mateusz.redosz.backend.db;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.type.CarType;
import pl.mateusz.redosz.backend.repository.CarRepository;

import java.math.BigDecimal;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class PopulateDb {
    private final CarRepository carRepository;

    @Bean
    CommandLineRunner initComputers() {
        return args -> {
            if(carRepository.count() == 0) {
                List<Car> cars = List.of(
                        createCar("Toyota", "Corolla", CarType.SEDAN,
                                "150.00", 2022, 35000, "GD12345"),

                        createCar("Volkswagen", "Passat", CarType.SEDAN,
                                "180.00", 2021, 48000, "GD23456"),

                        createCar("Skoda", "Octavia", CarType.SEDAN,
                                "160.00", 2023, 22000, "GD34567"),

                        createCar("BMW", "3 Series", CarType.SEDAN,
                                "250.00", 2022, 30000, "GD45678"),

                        createCar("Toyota", "RAV4", CarType.SUV,
                                "280.00", 2023, 18000, "GD56789"),

                        createCar("Hyundai", "Tucson", CarType.SUV,
                                "230.00", 2022, 27000, "GD67890"),

                        createCar("Kia", "Sportage", CarType.SUV,
                                "240.00", 2024, 12000, "GD78901"),

                        createCar("Volkswagen", "Tiguan", CarType.SUV,
                                "260.00", 2023, 21000, "GD89012"),

                        createCar("Ford", "Transit", CarType.VAN,
                                "320.00", 2022, 55000, "GD90123"),

                        createCar("Mercedes-Benz", "Vito", CarType.VAN,
                                "350.00", 2023, 40000, "GD01234")
                );

                carRepository.saveAll(cars);
            }
        };
    }

    private Car createCar(String make, String model, CarType type, String dailyRate, int year, int mileage, String plate) {
        return Car.builder()
                .make(make)
                .model(model)
                .type(type)
                .dailyRate(new BigDecimal(dailyRate))
                .year(year)
                .mileage(mileage)
                .plate(plate)
                .build();
    }
}
