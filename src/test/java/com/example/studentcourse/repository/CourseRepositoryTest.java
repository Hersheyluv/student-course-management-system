package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void findByCodeReturnsCourse() {
        courseRepository.save(new Course("CS222", "Algorithms", "Prof. Search", 4));

        assertThat(courseRepository.findByCode("CS222"))
                .isPresent()
                .get()
                .extracting(Course::getTitle)
                .isEqualTo("Algorithms");
    }

    @Test
    void courseCodeMustBeUnique() {
        courseRepository.saveAndFlush(new Course("CS333", "First Course", "Dr. One", 3));

        assertThatThrownBy(() -> courseRepository.saveAndFlush(new Course("CS333", "Duplicate Course", "Dr. Two", 3)))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
