package com.company.coursemanagement.application.dto.course;

public record CourseResponseDTO(
        Long id,
        String code,
        String name,
        String description,
        Integer maxCapacity
) {
}
