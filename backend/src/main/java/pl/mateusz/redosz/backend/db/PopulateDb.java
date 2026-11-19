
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
    CommandLineRunner initCars() {
        return args -> {
            if (carRepository.count() == 0) {

                List<Car> cars = List.of(
                        createCar("Toyota", "Corolla", CarType.SEDAN,
                                "150.00", 2022, 35000, "GD12345",
                                "/images/cars/960px-2019-2022_Toyota_Corolla.jpg"),

                        createCar("Volkswagen", "Passat", CarType.SEDAN,
                                "180.00", 2021, 48000, "GD23456",
                                "/images/cars/Volkswagen_Passat.jpg"),

                        createCar("Skoda", "Octavia", CarType.SEDAN,
                                "160.00", 2023, 22000, "GD34567",
                                "/images/cars/2011_Skoda_Octavia_dark_blue_front.jpg"),

                        createCar("BMW", "3 Series", CarType.SEDAN,
                                "250.00", 2022, 30000, "GD45678",
                                "/images/cars/960px-BMW3Series2025.jpg"),

                        createCar("Toyota", "RAV4", CarType.SUV,
                                "280.00", 2023, 18000, "GD56789",
                                "/images/cars/500px-Toyota_RAV4_174135.jpg"),

                        createCar("Hyundai", "Tucson", CarType.SUV,
                                "230.00", 2022, 27000, "GD67890",
                                "/images/cars/960px-Hyundai_Tucson_(NX4).png"),

                        createCar("Kia", "Sportage", CarType.SUV,
                                "240.00", 2024, 12000, "GD78901",
                                "/images/cars/960px-Kia-Sportage.jpg"),

                        createCar("Volkswagen", "Tiguan", CarType.SUV,
                                "260.00", 2023, 21000, "GD89012",
                                "/images/cars/960px-Volkswagen_Tiguan_114417.jpg"),

                        createCar("Ford", "Transit", CarType.VAN,
                                "320.00", 2022, 55000, "GD90123",
                                "/images/cars/960px-Ford_Transit_T8_004.jpg"),

                        createCar("Mercedes-Benz", "Vito", CarType.VAN,
                                "350.00", 2023, 40000, "GD01234",
                                "/images/cars/960px-HV-444-MP.jpg")
                );

                carRepository.saveAll(cars);
            }
        };
    }

    private Car createCar(String make, String model, CarType type, String dailyRate, int year, int mileage, String plate, String img) {
        return Car.builder()
                .make(make)
                .model(model)
                .type(type)
                .dailyRate(new BigDecimal(dailyRate))
                .year(year)
                .mileage(mileage)
                .plate(plate)
                .img(img)
                .build();
    }
}
