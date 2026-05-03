package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Override
    @EntityGraph(attributePaths = "course")
    List<Student> findAll();

    Optional<Student> findByEmail(String email);

    @Query("""
            select s.id as studentId,
                   concat(s.firstName, ' ', s.lastName) as studentName,
                   s.email as email,
                   c.code as courseCode,
                   c.title as courseTitle,
                   c.instructor as instructor
            from Student s
            inner join s.course c
            order by s.lastName, s.firstName
            """)
    List<StudentCourseView> findStudentCourseDetails();
}
