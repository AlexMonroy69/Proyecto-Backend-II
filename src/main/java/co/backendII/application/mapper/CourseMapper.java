package co.backendII.application.mapper;

import co.backendII.application.dto.course.CourseRequestDTO;
import co.backendII.application.dto.course.CourseResponseDTO;
import co.backendII.domain.models.Course;

public final class CourseMapper {

    private CourseMapper() {
    }

    public static Course toEntity(Long id, CourseRequestDTO dto) {
        return new Course(id, dto.code(), dto.name(), dto.description(), dto.maxCapacity());
    }

    public static CourseResponseDTO toResponseDTO(Course course) {
        return new CourseResponseDTO(
                course.getId(),
                course.getCode(),
                course.getName(),
                course.getDescription(),
                course.getMaxCapacity()
        );
    }
}
