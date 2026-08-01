package com.company.coursemanagement.application.service;

import com.company.coursemanagement.application.dto.enrollment.EnrollmentRequestDTO;
import com.company.coursemanagement.application.dto.enrollment.EnrollmentResponseDTO;
import com.company.coursemanagement.application.mapper.EnrollmentMapper;
import com.company.coursemanagement.domain.model.Course;
import com.company.coursemanagement.domain.model.Enrollment;
import com.company.coursemanagement.domain.model.EnrollmentStatus;
import com.company.coursemanagement.domain.model.Student;
import com.company.coursemanagement.domain.repository.CourseRepository;
import com.company.coursemanagement.domain.repository.EnrollmentRepository;
import com.company.coursemanagement.domain.repository.StudentRepository;
import com.company.coursemanagement.shared.exception.BusinessException;
import com.company.coursemanagement.shared.exception.CourseNotFoundException;
import com.company.coursemanagement.shared.exception.EnrollmentNotFoundException;
import com.company.coursemanagement.shared.exception.StudentNotFoundException;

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
