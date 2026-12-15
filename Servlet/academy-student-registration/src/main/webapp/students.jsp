<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>

<head>

    <title>Student List</title>

    <style>

        body {
            font-family: Arial;
            margin: 40px;
            background: #f4f4f4;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #007bff;
            color: white;
        }

        .success {
            color: green;
        }

    </style>

</head>

<body>

    <h2>Registered Students</h2>

    <c:if test="${param.registered == '1'}">

        <p class="success">
            Student registered successfully!
        </p>

    </c:if>

    <c:if test="${not empty error}">

        <p style="color:red">
            <c:out value="${error}"/>
        </p>

    </c:if>

    <a href="${pageContext.request.contextPath}/register.jsp">
        Register New Student
    </a>

    <br><br>

    <table>

        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
        </tr>

        <c:forEach var="student" items="${students}">

            <tr>

                <td>
                    <c:out value="${student.studentId}"/>
                </td>

                <td>
                    <c:out value="${student.fullName}"/>
                </td>

                <td>
                    <c:out value="${student.email}"/>
                </td>

                <td>
                    <c:out value="${student.age}"/>
                </td>

                <td>
                    <c:out value="${student.course}"/>
                </td>

            </tr>

        </c:forEach>

    </table>

</body>
</html>