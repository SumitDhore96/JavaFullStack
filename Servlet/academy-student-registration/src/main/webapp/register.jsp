<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>

    <style>
        body {
            font-family: Arial;
            background: #f2f2f2;
        }

        .container {
            width: 400px;
            margin: 50px auto;
            padding: 25px;
            background: white;
            border-radius: 10px;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #007bff;
            color: white;
            border: none;
            cursor: pointer;
        }

        .error {
            color: red;
        }
    </style>

</head>

<body>

<div class="container">

    <h2>Student Registration</h2>

    <c:if test="${not empty error}">
        <p class="error">
            <c:out value="${error}"/>
        </p>
    </c:if>

    <form action="${pageContext.request.contextPath}/register"
          method="post">

        <label>Full Name</label>

        <input type="text"
               name="full_name"
               value="${param.full_name}"
               required>

        <label>Email</label>

        <input type="email"
               name="email"
               value="${param.email}"
               required>

        <label>Age</label>

        <input type="number"
               name="age"
               min="16"
               max="100"
               value="${param.age}"
               required>

        <label>Course</label>

        <select name="course" required>

            <option value="">Select Course</option>

            <option value="Java Full Stack">Java Full Stack</option>

            <option value="Python">Python</option>

            <option value="Web Development">Web Development</option>

            <option value="Data Science">Data Science</option>

        </select>

        <button type="submit">
            Register Student
        </button>

    </form>

</div>

</body>
</html>