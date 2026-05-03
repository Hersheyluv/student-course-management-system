$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
$output = Join-Path $root "Student_Course_Management_Submission.pdf"
$githubUrl = "https://github.com/Hersheyluv/student-course-management-system"

$lines = @(
    "Student Course Management System - Submission Report",
    "",
    "GitHub URL: $githubUrl",
    "",
    "1. Entity Relationship Design",
    "The application manages two entities: Course and Student. Course has id, code, title, instructor, and credits.",
    "Student has id, firstName, lastName, email, yearLevel, and course. A Course can contain many Students, while",
    "each Student belongs to one Course. This is implemented with @OneToMany(mappedBy = ""course"") in Course and",
    "@ManyToOne with @JoinColumn(name = ""course_id"") in Student. Student email and Course code are unique.",
    "",
    "2. Database Population",
    "JPA creates the database tables from entity annotations. The application uses H2 with the URL",
    "jdbc:h2:mem:student_course_db. The DataSeeder class implements CommandLineRunner and inserts 10 Course rows",
    "and 10 Student rows during application startup.",
    "",
    "3. Create Operation",
    "Create forms are available at /students/new and /courses/new. JSP pages use Spring form tags and submit data",
    "to StudentController#create and CourseController#create. The controllers validate user input and catch",
    "DataIntegrityViolationException to handle duplicate student email or course code values cleanly.",
    "",
    "Important code:",
    "StudentService.save(student, courseId) loads the selected Course, assigns it to the Student, and saves it.",
    "CourseService.save(course) persists new Course records through CourseRepository.",
    "",
    "4. Read Operation",
    "Read pages are available at /students and /courses. Controllers call the service layer, bind collections to",
    "the MVC model, and render JSP tables with JSTL and Expression Language.",
    "",
    "Custom inner join query:",
    "StudentRepository#findStudentCourseDetails uses JPQL: from Student s inner join s.course c. It returns the",
    "StudentCourseView projection with student name, email, course code, course title, and instructor. The result",
    "is displayed at /students/course-details.",
    "",
    "5. Update Operation",
    "Update pages are available at /students/{id}/edit and /courses/{id}/edit. Existing data is loaded into the",
    "same JSP forms used for create. StudentController#update and CourseController#update pass the submitted data",
    "to service methods that update the editable fields and save through JpaRepository.",
    "",
    "6. View Layer and Styling",
    "The JSP files are stored under src/main/webapp/WEB-INF/views. Shared CSS is stored in",
    "src/main/resources/static/css/styles.css. The interface includes navigation, styled forms, validation errors,",
    "success messages, and responsive tables.",
    "",
    "7. Testing",
    "Repository tests use @DataJpaTest to verify the custom join query and uniqueness constraints. Service tests",
    "use JUnit and Mockito to verify save, update, and missing-record behavior for StudentService and CourseService.",
    "",
    "8. Challenges Faced and Solutions",
    "Challenge: JSP support in modern Spring Boot needs extra configuration. Solution: added tomcat-embed-jasper,",
    "Jakarta JSTL dependencies, WAR packaging, and Spring MVC view prefix/suffix settings.",
    "",
    "Challenge: Duplicate emails and course codes can cause database constraint exceptions. Solution: controllers",
    "catch DataIntegrityViolationException and return clear field-level messages on the same form.",
    "",
    "Challenge: Lazy loading can affect JSP list rendering. Solution: StudentRepository overrides findAll with",
    "@EntityGraph(attributePaths = ""course"") so student list pages can safely display course details.",
    "",
    "9. Screenshots",
    "Screenshots to include after running the web interface: home page, student list, add student form, edit student",
    "form, course list, add course form, and student-course join details page. The implementation is ready for these",
    "screenshots at http://localhost:8080/ after running mvn spring-boot:run.",
    "",
    "10. Project Files",
    "Main files: Student.java, Course.java, StudentRepository.java, CourseRepository.java, StudentService.java,",
    "CourseService.java, StudentController.java, CourseController.java, DataSeeder.java, JSP pages, styles.css,",
    "repository tests, and service tests."
)

function Escape-PdfText([string]$text) {
    return $text.Replace("\", "\\").Replace("(", "\(").Replace(")", "\)")
}

$pageLineLimit = 42
$pages = @()
for ($i = 0; $i -lt $lines.Count; $i += $pageLineLimit) {
    $end = [Math]::Min($i + $pageLineLimit - 1, $lines.Count - 1)
    $pages += ,($lines[$i..$end])
}

$objects = New-Object System.Collections.Generic.List[string]
$objects.Add("<< /Type /Catalog /Pages 2 0 R >>")
$kids = @()
for ($p = 0; $p -lt $pages.Count; $p++) {
    $pageObjNum = 3 + ($p * 2)
    $kids += "$pageObjNum 0 R"
}
$objects.Add("<< /Type /Pages /Kids [" + ($kids -join " ") + "] /Count " + $pages.Count + " >>")

for ($p = 0; $p -lt $pages.Count; $p++) {
    $pageObjNum = 3 + ($p * 2)
    $contentObjNum = $pageObjNum + 1
    $objects.Add("<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Resources << /Font << /F1 << /Type /Font /Subtype /Type1 /BaseFont /Helvetica >> >> >> /Contents $contentObjNum 0 R >>")

    $content = "BT`n/F1 10 Tf`n50 742 Td`n14 TL`n"
    foreach ($line in $pages[$p]) {
        $content += "(" + (Escape-PdfText $line) + ") Tj`nT*`n"
    }
    $content += "ET"
    $objects.Add("<< /Length " + ([System.Text.Encoding]::ASCII.GetByteCount($content)) + " >>`nstream`n$content`nendstream")
}

$builder = New-Object System.Text.StringBuilder
[void]$builder.Append("%PDF-1.4`n")
$offsets = @(0)
for ($i = 0; $i -lt $objects.Count; $i++) {
    $offsets += [System.Text.Encoding]::ASCII.GetByteCount($builder.ToString())
    [void]$builder.Append(($i + 1).ToString() + " 0 obj`n")
    [void]$builder.Append($objects[$i] + "`n")
    [void]$builder.Append("endobj`n")
}
$xrefOffset = [System.Text.Encoding]::ASCII.GetByteCount($builder.ToString())
[void]$builder.Append("xref`n")
[void]$builder.Append("0 " + ($objects.Count + 1) + "`n")
[void]$builder.Append("0000000000 65535 f `n")
for ($i = 1; $i -lt $offsets.Count; $i++) {
    [void]$builder.Append($offsets[$i].ToString("0000000000") + " 00000 n `n")
}
[void]$builder.Append("trailer`n")
[void]$builder.Append("<< /Size " + ($objects.Count + 1) + " /Root 1 0 R >>`n")
[void]$builder.Append("startxref`n")
[void]$builder.Append($xrefOffset.ToString() + "`n")
[void]$builder.Append("%%EOF")

[System.IO.File]::WriteAllText($output, $builder.ToString(), [System.Text.Encoding]::ASCII)
Write-Output $output
