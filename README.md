# Student Course Management System

Spring Boot MVC application for managing two related entities: students and courses.

## Features

- JPA entities with a `Course` one-to-many `Student` relationship.
- H2 in-memory database with 10 seeded courses and 10 seeded students.
- Create, read, and update flows for both students and courses.
- JSP views using JSTL, Spring form tags, and shared CSS.
- Repository custom JPQL inner join projection for student-course details.
- Validation and duplicate-key handling for student email and course code.
- Repository and service tests with JUnit, AssertJ, Spring Data JPA, and Mockito.

## Run

```powershell
mvn spring-boot:run
```

Then open:

- Application: `http://localhost:8080/`
- H2 Console: `http://localhost:8080/h2-console`

H2 JDBC URL: `jdbc:h2:mem:student_course_db`

## Test

```powershell
mvn test
```

## Main URLs

- `/students` lists students.
- `/students/new` creates a student.
- `/students/{id}/edit` updates a student.
- `/courses` lists courses.
- `/courses/new` creates a course.
- `/courses/{id}/edit` updates a course.
- `/students/course-details` displays the custom inner join result.
