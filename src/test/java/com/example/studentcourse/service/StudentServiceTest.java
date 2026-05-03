package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseService courseService;

    @InjectMocks
    private StudentService studentService;

    @Test
    void saveAssignsCourseBeforePersistingStudent() {
        Course course = new Course("CS101", "Programming", "Dr. Rao", 4);
        Student student = new Student("Ravi", "Khan", "ravi.khan@example.com", 1, null);
        when(courseService.findById(3L)).thenReturn(course);
        when(studentRepository.save(student)).thenReturn(student);

        Student saved = studentService.save(student, 3L);

        assertThat(saved.getCourse()).isSameAs(course);
        verify(studentRepository).save(student);
    }

    @Test
    void updateChangesStudentFieldsAndCourse() {
        Course originalCourse = new Course("CS101", "Programming", "Dr. Rao", 4);
        Course newCourse = new Course("CS205", "Data Structures", "Prof. Iyer", 4);
        Student existing = new Student("Ravi", "Khan", "ravi.khan@example.com", 1, originalCourse);
        Student update = new Student("Riya", "Kapoor", "riya.kapoor@example.com", 2, null);
        when(studentRepository.findById(8L)).thenReturn(Optional.of(existing));
        when(courseService.findById(4L)).thenReturn(newCourse);
        when(studentRepository.save(existing)).thenReturn(existing);

        Student saved = studentService.update(8L, update, 4L);

        assertThat(saved.getFirstName()).isEqualTo("Riya");
        assertThat(saved.getLastName()).isEqualTo("Kapoor");
        assertThat(saved.getEmail()).isEqualTo("riya.kapoor@example.com");
        assertThat(saved.getYearLevel()).isEqualTo(2);
        assertThat(saved.getCourse()).isSameAs(newCourse);
        verify(studentRepository).save(existing);
    }

    @Test
    void findByIdThrowsWhenStudentIsMissing() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.findById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Student not found");
    }
}
