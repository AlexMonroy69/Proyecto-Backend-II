package co.backendII.domain.repository;

import co.backendII.domain.models.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository {

    Enrollment save(Enrollment enrollment);

    Optional<Enrollment> findById(Long id);

    List<Enrollment> findAll();

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    Enrollment update(Enrollment enrollment);

    void deleteById(Long id);

    boolean existsById(Long id);
}
