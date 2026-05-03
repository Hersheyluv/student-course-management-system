<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Form</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css' />">
</head>
<body>
<jsp:include page="../partials/header.jsp"/>
<main class="page">
    <section class="panel">
        <div class="page-title">
            <h2><c:choose><c:when test="${empty student.id}">Add Student</c:when><c:otherwise>Edit Student</c:otherwise></c:choose></h2>
        </div>
        <c:choose>
            <c:when test="${empty student.id}">
                <c:url var="formAction" value="/students"/>
            </c:when>
            <c:otherwise>
                <c:url var="formAction" value="/students/${student.id}"/>
            </c:otherwise>
        </c:choose>
        <form:form method="post" modelAttribute="student" action="${formAction}">
            <div class="form-grid">
                <div class="field">
                    <form:label path="firstName">First Name</form:label>
                    <form:input path="firstName"/>
                    <form:errors path="firstName" cssClass="error"/>
                </div>
                <div class="field">
                    <form:label path="lastName">Last Name</form:label>
                    <form:input path="lastName"/>
                    <form:errors path="lastName" cssClass="error"/>
                </div>
                <div class="field">
                    <form:label path="email">Email</form:label>
                    <form:input path="email"/>
                    <form:errors path="email" cssClass="error"/>
                </div>
                <div class="field">
                    <form:label path="yearLevel">Year Level</form:label>
                    <form:input path="yearLevel" type="number" min="1" max="4"/>
                    <form:errors path="yearLevel" cssClass="error"/>
                </div>
                <div class="field full">
                    <label for="courseId">Course</label>
                    <select id="courseId" name="courseId" required>
                        <option value="">Select a course</option>
                        <c:forEach var="course" items="${courses}">
                            <c:choose>
                                <c:when test="${not empty student.course and student.course.id == course.id}">
                                    <option value="${course.id}" selected>${course.code} - ${course.title}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${course.id}">${course.code} - ${course.title}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                    <form:errors path="course" cssClass="error"/>
                </div>
            </div>
            <div class="actions">
                <button class="button" type="submit">Save Student</button>
                <a class="button secondary" href="<c:url value='/students' />">Cancel</a>
            </div>
        </form:form>
    </section>
</main>
</body>
</html>
