package com.example.courseapi.service;

import com.example.courseapi.dto.CourseDTO;
import com.example.courseapi.model.*;
import com.example.courseapi.patterns.CourseBuilder;
import com.example.courseapi.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public void processAndSave(CourseDTO dto) throws Exception {
        repository.create(convertToEntity(dto));
    }

    public List<Course> getAllCourses() throws Exception {
        return repository.findAll();
    }

    public void updateCourse(int id, CourseDTO dto) throws Exception {
        repository.update(id, convertToEntity(dto));
    }

    public void deleteCourse(int id) throws Exception {
        repository.delete(id);
    }

    // Применяем паттерн Builder для трансформации DTO в модель [cite: 31]
    private Course convertToEntity(CourseDTO dto) {
        return new CourseBuilder()
                .name(dto.name())
                .credits(dto.credits())
                .type(dto.type())
                .extra(dto.extra())
                .instructor(new Instructor(dto.instructorId(), "Staff", "staff@edu.com"))
                .build();
    }
}