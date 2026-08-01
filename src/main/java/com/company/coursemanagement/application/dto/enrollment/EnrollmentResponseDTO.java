package com.company.coursemanagement.application.dto.enrollment;

import com.company.coursemanagement.domain.model.EnrollmentStatus;

import java.time.LocalDate;

public record EnrollmentResponseDTO(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate enrollmentDate,
        EnrollmentStatus status
) {
}
