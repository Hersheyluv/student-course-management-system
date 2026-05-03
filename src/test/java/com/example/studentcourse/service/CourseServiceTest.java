package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.repository.CourseRepository;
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
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void updateChangesCourseFields() {
        Course existing = new Course("CS101", "Old", "Old Teacher", 3);
        Course update = new Course("CS102", "New", "New Teacher", 4);
        when(courseRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(courseRepository.save(existing)).thenReturn(existing);

        Course saved = courseService.update(1L, update);

        assertThat(saved.getCode()).isEqualTo("CS102");
        assertThat(saved.getTitle()).isEqualTo("New");
        assertThat(saved.getInstructor()).isEqualTo("New Teacher");
        assertThat(saved.getCredits()).isEqualTo(4);
        verify(courseRepository).save(existing);
    }

    @Test
    void findByIdThrowsWhenCourseIsMissing() {
        when(courseRepository.findById(50L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.findById(50L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Course not found");
    }
}
