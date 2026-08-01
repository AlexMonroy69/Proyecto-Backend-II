package co.backendII.application.dto.enrollment;

import co.backendII.domain.models.EnrollmentStatus;

import java.time.LocalDate;

public record EnrollmentResponseDTO(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate enrollmentDate,
        EnrollmentStatus status
) {
}
