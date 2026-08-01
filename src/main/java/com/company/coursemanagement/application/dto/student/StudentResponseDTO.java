package com.company.coursemanagement.application.dto.student;

import java.time.LocalDate;

public record StudentResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        LocalDate birthDate
) {
}
