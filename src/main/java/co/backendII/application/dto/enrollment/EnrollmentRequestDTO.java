package co.backendII.application.dto.enrollment;

public record EnrollmentRequestDTO(
        Long studentId,
        Long courseId
) {
}
