# Student Course Management System - Submission Report

## Entity Relationship Design

The application manages two entities: `Course` and `Student`.

- `Course` has `id`, `code`, `title`, `instructor`, and `credits`.
- `Student` has `id`, `firstName`, `lastName`, `email`, `yearLevel`, and `course`.
- One course can have many students, implemented using `@OneToMany(mappedBy = "course")`.
- Each student belongs to one course, implemented using `@ManyToOne` and `@JoinColumn(name = "course_id")`.
- Course codes and student emails are unique to demonstrate integrity violation handling.

## Populate Database

The `DataSeeder` class implements `CommandLineRunner`. On application startup it creates:

- 10 rows in the `courses` table.
- 10 rows in the `students` table.

Hibernate creates the tables automatically from JPA annotations because `spring.jpa.hibernate.ddl-auto=create-drop` is configured.

## Create Operation

Create forms are implemented with JSP and Spring form tags:

- `src/main/webapp/WEB-INF/views/students/form.jsp`
- `src/main/webapp/WEB-INF/views/courses/form.jsp`

Controllers handle submissions:

- `StudentController#create`
- `CourseController#create`

Both controllers validate form data and catch `DataIntegrityViolationException` for duplicate email or course code values.

## Read Operation

List views display all records:

- `src/main/webapp/WEB-INF/views/students/list.jsp`
- `src/main/webapp/WEB-INF/views/courses/list.jsp`

The service layer fetches data from repositories and binds it to JSP views through the MVC model.

The repository custom inner join query is implemented in `StudentRepository#findStudentCourseDetails`. It joins `Student` and `Course` and returns a projection named `StudentCourseView`.

## Update Operation

Update forms reuse the same JSP form pages as create operations. Existing entity data is loaded by ID and submitted to:

- `StudentController#update`
- `CourseController#update`

The service layer updates only the editable fields and saves the modified entity through the repository.

## Testing

Repository tests:

- `StudentRepositoryTest`
- `CourseRepositoryTest`

Service tests:

- `StudentServiceTest`
- `CourseServiceTest`

These tests cover custom query behavior, unique constraints, entity lookup, save behavior, and update behavior.

## Challenges Faced

JSP support in modern Spring Boot requires JSP dependencies and a webapp view folder. The project uses `tomcat-embed-jasper`, Jakarta JSTL dependencies, and WAR packaging so the JSP pages are resolved correctly.

Duplicate values for email and course code can cause database constraint failures. The controllers catch `DataIntegrityViolationException` and return field-level error messages instead of showing a server error page.

## Screenshots To Add

After running the application, capture and paste screenshots of:

- Home page
- Student list
- Add student form
- Edit student form
- Course list
- Add course form
- Student course details join view

## GitHub URL

Add your repository URL here after pushing the project:

`https://github.com/<your-username>/student-course-management-system`
