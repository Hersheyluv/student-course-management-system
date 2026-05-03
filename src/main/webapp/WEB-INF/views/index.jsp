<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Course Management</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css' />">
</head>
<body>
<jsp:include page="partials/header.jsp"/>
<main class="page">
    <section class="grid">
        <article class="stat">
            <h2>Students</h2>
            <p>Create, read, and update student records with assigned courses.</p>
            <a class="button" href="<c:url value='/students' />">Manage Students</a>
        </article>
        <article class="stat">
            <h2>Courses</h2>
            <p>Create, read, and update course records with unique course codes.</p>
            <a class="button" href="<c:url value='/courses' />">Manage Courses</a>
        </article>
        <article class="stat">
            <h2>Student Course Join</h2>
            <p>View the custom repository query that joins students with courses.</p>
            <a class="button" href="<c:url value='/students/course-details' />">View Details</a>
        </article>
    </section>
</main>
</body>
</html>
