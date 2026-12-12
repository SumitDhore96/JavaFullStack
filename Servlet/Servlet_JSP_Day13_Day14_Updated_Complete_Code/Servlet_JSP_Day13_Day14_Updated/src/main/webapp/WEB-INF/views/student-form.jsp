<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <a href="${pageContext.request.contextPath}/students">Student Directory</a>
    <h1>${student == null ? 'Add Student' : 'Update Student'}</h1>
    <p class="error">${error}</p>

    <form method="post" action="${pageContext.request.contextPath}/student-form">
        <c:if test="${student != null}">
            <label>Student ID</label>
            <input type="text" value="${student.studentId}" readonly>
            <input type="hidden" name="studentId" value="${student.studentId}">
        </c:if>

        <label>Full name</label>
        <input name="fullName" value="${student != null ? student.fullName : formFullName}" required>

        <label>Email</label>
        <input type="email" name="email" value="${student != null ? student.email : formEmail}" required>

        <label>Age</label>
        <input type="number" name="age" value="${student != null ? student.age : formAge}" min="1" max="120" required>

        <label>Course</label>
        <input name="course" value="${student != null ? student.course : formCourse}" required>

        <input type="hidden" name="action" value="${student == null ? 'insert' : 'update'}">
        <button type="submit">${student == null ? 'Save Student' : 'Update Student'}</button>
    </form>
</main>
</body>
</html>
