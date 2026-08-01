package co.backendII.application.service;

import co.backendII.application.dto.course.CourseRequestDTO;
import co.backendII.application.dto.course.CourseResponseDTO;
import co.backendII.application.mapper.CourseMapper;
import co.backendII.domain.models.Course;
import co.backendII.domain.repository.CourseRepository;
import co.backendII.application.Exceptions.CourseNotFoundException;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseResponseDTO create(CourseRequestDTO dto) {
        Course course = CourseMapper.toEntity(null, dto);
        Course saved = courseRepository.save(course);
        return CourseMapper.toResponseDTO(saved);
    }

    public CourseResponseDTO findById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
        return CourseMapper.toResponseDTO(course);
    }

    public List<CourseResponseDTO> findAll() {
        return courseRepository.findAll().stream()
                .map(CourseMapper::toResponseDTO)
                .toList();
    }

    public CourseResponseDTO update(Long id, CourseRequestDTO dto) {
        if (!courseRepository.existsById(id)) {
            throw new CourseNotFoundException(id);
        }
        Course course = CourseMapper.toEntity(id, dto);
        Course updated = courseRepository.update(course);
        return CourseMapper.toResponseDTO(updated);
    }

    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new CourseNotFoundException(id);
        }
        courseRepository.deleteById(id);
    }
}
