<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Course Form</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css' />">
</head>
<body>
<jsp:include page="../partials/header.jsp"/>
<main class="page">
    <section class="panel">
        <div class="page-title">
            <h2><c:choose><c:when test="${empty course.id}">Add Course</c:when><c:otherwise>Edit Course</c:otherwise></c:choose></h2>
        </div>
        <c:choose>
            <c:when test="${empty course.id}">
                <c:url var="formAction" value="/courses"/>
            </c:when>
            <c:otherwise>
                <c:url var="formAction" value="/courses/${course.id}"/>
            </c:otherwise>
        </c:choose>
        <form:form method="post" modelAttribute="course" action="${formAction}">
            <div class="form-grid">
                <div class="field">
                    <form:label path="code">Code</form:label>
                    <form:input path="code"/>
                    <form:errors path="code" cssClass="error"/>
                </div>
                <div class="field">
                    <form:label path="title">Title</form:label>
                    <form:input path="title"/>
                    <form:errors path="title" cssClass="error"/>
                </div>
                <div class="field">
                    <form:label path="instructor">Instructor</form:label>
                    <form:input path="instructor"/>
                    <form:errors path="instructor" cssClass="error"/>
                </div>
                <div class="field">
                    <form:label path="credits">Credits</form:label>
                    <form:input path="credits" type="number" min="1"/>
                    <form:errors path="credits" cssClass="error"/>
                </div>
            </div>
            <div class="actions">
                <button class="button" type="submit">Save Course</button>
                <a class="button secondary" href="<c:url value='/courses' />">Cancel</a>
            </div>
        </form:form>
    </section>
</main>
</body>
</html>
