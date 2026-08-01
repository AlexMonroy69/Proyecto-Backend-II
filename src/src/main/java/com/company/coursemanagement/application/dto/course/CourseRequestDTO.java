package com.company.coursemanagement.application.dto.course;

public record CourseRequestDTO(
        String code,
        String name,
        String description,
        Integer maxCapacity
) {
}
