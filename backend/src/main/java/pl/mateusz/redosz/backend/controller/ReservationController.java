package pl.mateusz.redosz.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.mateusz.redosz.backend.model.dto.ReservationRequestDto;
import pl.mateusz.redosz.backend.model.dto.ReservationResponseDto;
import pl.mateusz.redosz.backend.service.ReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<Void> makeReservation(@RequestBody ReservationRequestDto reservationRequestDto){
        reservationService.makeReservation(reservationRequestDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponseDto>> getAllReservations(){
        return ResponseEntity.ok(reservationService.getAllReservations());
    }

    @GetMapping("/customer/{phone}")
    public ResponseEntity<List<ReservationResponseDto>> getReservationsByCustomer(@PathVariable("phone") String phoneNumber){
        return ResponseEntity.ok(reservationService.getAllReservationsByCustomer(phoneNumber));
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<ReservationResponseDto>> getReservationsByDateRange(
            @RequestParam("start") LocalDate startDate,
            @RequestParam("end") LocalDate endDate
    ) {
        return ResponseEntity.ok(reservationService.getAllReservationsByDateRange(endDate, startDate));
    }
}
