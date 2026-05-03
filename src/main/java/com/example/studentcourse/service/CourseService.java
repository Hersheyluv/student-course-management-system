package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Course findById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
    }

    public Course save(Course course) {
        return courseRepository.save(course);
    }

    public Course update(Long id, Course updatedCourse) {
        Course course = findById(id);
        course.setCode(updatedCourse.getCode());
        course.setTitle(updatedCourse.getTitle());
        course.setInstructor(updatedCourse.getInstructor());
        course.setCredits(updatedCourse.getCredits());
        return courseRepository.save(course);
    }
}
