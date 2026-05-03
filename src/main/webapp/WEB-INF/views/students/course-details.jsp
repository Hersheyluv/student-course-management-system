<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Course Details</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css' />">
</head>
<body>
<jsp:include page="../partials/header.jsp"/>
<main class="page">
    <section class="panel">
        <div class="page-title">
            <h2>Student Course Details</h2>
        </div>
        <table>
            <thead>
            <tr>
                <th>Student ID</th>
                <th>Student</th>
                <th>Email</th>
                <th>Course Code</th>
                <th>Course</th>
                <th>Instructor</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="detail" items="${details}">
                <tr>
                    <td>${detail.studentId}</td>
                    <td>${detail.studentName}</td>
                    <td>${detail.email}</td>
                    <td>${detail.courseCode}</td>
                    <td>${detail.courseTitle}</td>
                    <td>${detail.instructor}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>
