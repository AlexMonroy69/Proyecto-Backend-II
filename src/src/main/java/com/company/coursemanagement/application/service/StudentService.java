package com.company.coursemanagement.application.service;

import com.company.coursemanagement.application.dto.student.StudentRequestDTO;
import com.company.coursemanagement.application.dto.student.StudentResponseDTO;
import com.company.coursemanagement.application.mapper.StudentMapper;
import com.company.coursemanagement.domain.model.Student;
import com.company.coursemanagement.domain.repository.StudentRepository;
import com.company.coursemanagement.shared.exception.StudentNotFoundException;

import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponseDTO create(StudentRequestDTO dto) {
        Student student = StudentMapper.toEntity(null, dto);
        Student saved = studentRepository.save(student);
        return StudentMapper.toResponseDTO(saved);
    }

    public StudentResponseDTO findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return StudentMapper.toResponseDTO(student);
    }

    public List<StudentResponseDTO> findAll() {
        return studentRepository.findAll().stream()
                .map(StudentMapper::toResponseDTO)
                .toList();
    }

    public StudentResponseDTO update(Long id, StudentRequestDTO dto) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        Student student = StudentMapper.toEntity(id, dto);
        Student updated = studentRepository.update(student);
        return StudentMapper.toResponseDTO(updated);
    }

    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }
}
