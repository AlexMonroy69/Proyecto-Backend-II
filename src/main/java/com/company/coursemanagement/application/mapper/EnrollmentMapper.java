package com.company.coursemanagement.application.mapper;

import com.company.coursemanagement.application.dto.enrollment.EnrollmentResponseDTO;
import com.company.coursemanagement.domain.model.Enrollment;

public final class EnrollmentMapper {

    private EnrollmentMapper() {
    }

    public static EnrollmentResponseDTO toResponseDTO(Enrollment enrollment) {
        return new EnrollmentResponseDTO(
                enrollment.getId(),
                enrollment.getStudentId(),
                enrollment.getCourseId(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus()
        );
    }
}
