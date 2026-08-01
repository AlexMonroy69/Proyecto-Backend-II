package co.backendII.application.service;

import co.backendII.application.dto.enrollment.EnrollmentRequestDTO;
import co.backendII.application.dto.enrollment.EnrollmentResponseDTO;
import co.backendII.application.mapper.EnrollmentMapper;
import co.backendII.domain.models.Course;
import co.backendII.domain.models.Enrollment;
import co.backendII.domain.models.EnrollmentStatus;
import co.backendII.domain.models.Student;
import co.backendII.domain.repository.CourseRepository;
import co.backendII.domain.repository.EnrollmentRepository;
import co.backendII.domain.repository.StudentRepository;
import co.backendII.application.Exceptions.BusinessException;
import co.backendII.application.Exceptions.CourseNotFoundException;
import co.backendII.application.Exceptions.EnrollmentNotFoundException;
import co.backendII.application.Exceptions.StudentNotFoundException;

import java.time.LocalDate;
import java.util.List;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                              StudentRepository studentRepository,
                              CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public EnrollmentResponseDTO create(EnrollmentRequestDTO dto) {
        Student student = studentRepository.findById(dto.studentId())
                .orElseThrow(() -> new StudentNotFoundException(dto.studentId()));
        Course course = courseRepository.findById(dto.courseId())
                .orElseThrow(() -> new CourseNotFoundException(dto.courseId()));

        boolean alreadyEnrolled = enrollmentRepository.findByStudentId(student.getId()).stream()
                .anyMatch(e -> e.getCourseId().equals(course.getId()) && e.getStatus() == EnrollmentStatus.ACTIVE);
        if (alreadyEnrolled) {
            throw new BusinessException("Student is already actively enrolled in this course");
        }

        long activeCount = enrollmentRepository.findByCourseId(course.getId()).stream()
                .filter(e -> e.getStatus() == EnrollmentStatus.ACTIVE)
                .count();
        if (activeCount >= course.getMaxCapacity()) {
            throw new BusinessException("Course has reached its maximum capacity");
        }

        Enrollment enrollment = new Enrollment(null, student.getId(), course.getId(),
                LocalDate.now(), EnrollmentStatus.ACTIVE);
        Enrollment saved = enrollmentRepository.save(enrollment);
        return EnrollmentMapper.toResponseDTO(saved);
    }

    public EnrollmentResponseDTO findById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
        return EnrollmentMapper.toResponseDTO(enrollment);
    }

    public List<EnrollmentResponseDTO> findAll() {
        return enrollmentRepository.findAll().stream()
                .map(EnrollmentMapper::toResponseDTO)
                .toList();
    }

    public EnrollmentResponseDTO cancel(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new BusinessException("Only active enrollments can be cancelled");
        }
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        Enrollment updated = enrollmentRepository.update(enrollment);
        return EnrollmentMapper.toResponseDTO(updated);
    }

    public void delete(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new EnrollmentNotFoundException(id);
        }
        enrollmentRepository.deleteById(id);
    }
}
