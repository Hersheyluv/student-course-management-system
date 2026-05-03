package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.StudentCourseView;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseService courseService;

    public StudentService(StudentRepository studentRepository, CourseService courseService) {
        this.studentRepository = studentRepository;
        this.courseService = courseService;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
    }

    public Student save(Student student, Long courseId) {
        Course course = courseService.findById(courseId);
        student.setCourse(course);
        return studentRepository.save(student);
    }

    public Student update(Long id, Student updatedStudent, Long courseId) {
        Student student = findById(id);
        Course course = courseService.findById(courseId);
        student.setFirstName(updatedStudent.getFirstName());
        student.setLastName(updatedStudent.getLastName());
        student.setEmail(updatedStudent.getEmail());
        student.setYearLevel(updatedStudent.getYearLevel());
        student.setCourse(course);
        return studentRepository.save(student);
    }

    public List<StudentCourseView> findStudentCourseDetails() {
        return studentRepository.findStudentCourseDetails();
    }
}
