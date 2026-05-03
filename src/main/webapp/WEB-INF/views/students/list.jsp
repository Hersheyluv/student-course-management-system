<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css' />">
</head>
<body>
<jsp:include page="../partials/header.jsp"/>
<main class="page">
    <section class="panel">
        <div class="page-title">
            <h2>Students</h2>
            <a class="button" href="<c:url value='/students/new' />">Add Student</a>
        </div>
        <c:if test="${not empty successMessage}">
            <div class="message success">${successMessage}</div>
        </c:if>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Year</th>
                <th>Course</th>
                <th>Action</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="student" items="${students}">
                <tr>
                    <td>${student.id}</td>
                    <td>${student.firstName} ${student.lastName}</td>
                    <td>${student.email}</td>
                    <td>${student.yearLevel}</td>
                    <td>${student.course.code} - ${student.course.title}</td>
                    <td><a class="button secondary" href="<c:url value='/students/${student.id}/edit' />">Edit</a></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>
