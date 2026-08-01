package com.company.coursemanagement.application.mapper;

import com.company.coursemanagement.application.dto.student.StudentRequestDTO;
import com.company.coursemanagement.application.dto.student.StudentResponseDTO;
import com.company.coursemanagement.domain.model.Student;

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
