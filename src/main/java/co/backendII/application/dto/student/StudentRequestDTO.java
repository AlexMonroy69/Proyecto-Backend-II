package co.backendII.application.dto.student;

import java.time.LocalDate;

public record StudentRequestDTO(
        String firstName,
        String lastName,
        String email,
        LocalDate birthDate
) {
}
