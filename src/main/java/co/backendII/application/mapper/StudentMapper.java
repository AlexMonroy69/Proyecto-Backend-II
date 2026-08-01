package co.backendII.application.mapper;

import co.backendII.application.dto.student.StudentRequestDTO;
import co.backendII.application.dto.student.StudentResponseDTO;
import co.backendII.domain.models.Student;

public final class StudentMapper {

    private StudentMapper() {
    }

    public static Student toEntity(Long id, StudentRequestDTO dto) {
        return new Student(id, dto.firstName(), dto.lastName(), dto.email(), dto.birthDate());
    }

    public static StudentResponseDTO toResponseDTO(Student student) {
        return new StudentResponseDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getBirthDate()
        );
    }
}
