<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Courses</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css' />">
</head>
<body>
<jsp:include page="../partials/header.jsp"/>
<main class="page">
    <section class="panel">
        <div class="page-title">
            <h2>Courses</h2>
            <a class="button" href="<c:url value='/courses/new' />">Add Course</a>
        </div>
        <c:if test="${not empty successMessage}">
            <div class="message success">${successMessage}</div>
        </c:if>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Code</th>
                <th>Title</th>
                <th>Instructor</th>
                <th>Credits</th>
                <th>Action</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="course" items="${courses}">
                <tr>
                    <td>${course.id}</td>
                    <td>${course.code}</td>
                    <td>${course.title}</td>
                    <td>${course.instructor}</td>
                    <td>${course.credits}</td>
                    <td><a class="button secondary" href="<c:url value='/courses/${course.id}/edit' />">Edit</a></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>
