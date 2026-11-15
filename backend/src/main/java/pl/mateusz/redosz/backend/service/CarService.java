package pl.mateusz.redosz.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.mateusz.redosz.backend.model.dto.CarDto;
import pl.mateusz.redosz.backend.model.mapper.CarMapper;
import pl.mateusz.redosz.backend.repository.CarRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository carRepository;

    public List<CarDto> getAllCars(){
        return carRepository.findAll().stream()
                .map(CarMapper::toDto)
                .toList();
    }
}
