package pl.mateusz.redosz.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.mateusz.redosz.backend.model.dto.CarDto;
import pl.mateusz.redosz.backend.service.CarService;

import java.util.List;

@RestController
@RequestMapping("cars")
@RequiredArgsConstructor
public class CarController {
    private final CarService carService;

    @GetMapping
    ResponseEntity<List<CarDto>> getAllCars(){
        return ResponseEntity.ok(carService.getAllCars());
    }
}
