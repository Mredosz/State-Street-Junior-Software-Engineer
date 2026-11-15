package pl.mateusz.redosz.backend.model.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record CustomerDto(String name,
                          String surname,
                          String email,
                          String phoneNumber,
                          LocalDate birthday) {
}
