package com.company.coursemanagement.application.dto.enrollment;

public record EnrollmentRequestDTO(
        Long studentId,
        Long courseId
) {
}
