package pl.mateusz.redosz.backend.model.mapper;

import pl.mateusz.redosz.backend.model.dto.CarDto;
import pl.mateusz.redosz.backend.model.entity.Car;

public class CarMapper {
    private CarMapper() {
        /* This utility class should not be instantiated */
    }


    public static CarDto toDto(Car car){
        return CarDto.builder()
                .make(car.getMake())
                .model(car.getModel())
                .carType(car.getType())
                .dailyRate(car.getDailyRate())
                .id(car.getId())
                .img(car.getImg())
                .build();
    }
}
