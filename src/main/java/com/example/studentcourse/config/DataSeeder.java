package com.example.studentcourse.config;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public DataSeeder(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) {
        if (courseRepository.count() > 0 || studentRepository.count() > 0) {
            return;
        }

        List<Course> courses = courseRepository.saveAll(List.of(
                new Course("CS101", "Programming Fundamentals", "Dr. Anika Rao", 4),
                new Course("CS205", "Data Structures", "Prof. Meera Iyer", 4),
                new Course("CS310", "Database Systems", "Dr. Rahul Menon", 3),
                new Course("CS320", "Web Application Development", "Prof. Kavita Shah", 3),
                new Course("CS330", "Operating Systems", "Dr. Vikram Sethi", 4),
                new Course("CS340", "Computer Networks", "Prof. Nisha Verma", 3),
                new Course("CS350", "Software Engineering", "Dr. Arjun Kapoor", 3),
                new Course("CS410", "Cloud Computing", "Prof. Leela Thomas", 3),
                new Course("CS420", "Machine Learning", "Dr. Neeraj Singh", 4),
                new Course("CS430", "Cybersecurity", "Prof. Priya Nair", 3)
        ));

        studentRepository.saveAll(List.of(
                new Student("Aarav", "Sharma", "aarav.sharma@example.com", 1, courses.get(0)),
                new Student("Diya", "Patel", "diya.patel@example.com", 2, courses.get(1)),
                new Student("Ishaan", "Reddy", "ishaan.reddy@example.com", 3, courses.get(2)),
                new Student("Ananya", "Gupta", "ananya.gupta@example.com", 2, courses.get(3)),
                new Student("Kabir", "Mehta", "kabir.mehta@example.com", 4, courses.get(4)),
                new Student("Saanvi", "Joshi", "saanvi.joshi@example.com", 1, courses.get(5)),
                new Student("Vihaan", "Kumar", "vihaan.kumar@example.com", 3, courses.get(6)),
                new Student("Myra", "Nair", "myra.nair@example.com", 4, courses.get(7)),
                new Student("Reyansh", "Chopra", "reyansh.chopra@example.com", 2, courses.get(8)),
                new Student("Tara", "Das", "tara.das@example.com", 1, courses.get(9))
        ));
    }
}
