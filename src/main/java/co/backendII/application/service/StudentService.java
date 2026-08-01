package co.backendII.application.service;

import co.backendII.application.dto.student.StudentRequestDTO;
import co.backendII.application.dto.student.StudentResponseDTO;
import co.backendII.application.mapper.StudentMapper;
import co.backendII.domain.models.Student;
import co.backendII.domain.repository.StudentRepository;
import co.backendII.application.Exceptions.StudentNotFoundException;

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
