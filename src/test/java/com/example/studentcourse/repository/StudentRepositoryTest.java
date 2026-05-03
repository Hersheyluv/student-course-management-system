package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void findStudentCourseDetailsReturnsInnerJoinProjection() {
        Course course = courseRepository.save(new Course("CS999", "Testing Spring Apps", "Dr. Test", 3));
        studentRepository.save(new Student("Nina", "Roy", "nina.roy@example.com", 2, course));

        List<StudentCourseView> details = studentRepository.findStudentCourseDetails();

        assertThat(details).hasSize(1);
        assertThat(details.get(0).getStudentName()).isEqualTo("Nina Roy");
        assertThat(details.get(0).getCourseCode()).isEqualTo("CS999");
        assertThat(details.get(0).getCourseTitle()).isEqualTo("Testing Spring Apps");
    }

    @Test
    void studentEmailMustBeUnique() {
        Course course = courseRepository.save(new Course("CS111", "Intro Course", "Dr. Unique", 3));
        studentRepository.saveAndFlush(new Student("Asha", "Sen", "asha.sen@example.com", 1, course));

        Student duplicate = new Student("Asha", "Raman", "asha.sen@example.com", 1, course);

        assertThatThrownBy(() -> studentRepository.saveAndFlush(duplicate))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
