package com.company.coursemanagement.application.service;

import com.company.coursemanagement.application.dto.course.CourseRequestDTO;
import com.company.coursemanagement.application.dto.course.CourseResponseDTO;
import com.company.coursemanagement.application.mapper.CourseMapper;
import com.company.coursemanagement.domain.model.Course;
import com.company.coursemanagement.domain.repository.CourseRepository;
import com.company.coursemanagement.shared.exception.CourseNotFoundException;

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
