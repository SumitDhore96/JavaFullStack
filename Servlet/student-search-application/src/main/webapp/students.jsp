<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>

        <!DOCTYPE html>
        <html>

        <head>
            <meta charset="UTF-8">
            <title>Student Search System</title>

            <style>
                * {
                    box-sizing: border-box;
                }

                body {
                    font-family: Arial, sans-serif;
                    background: #f4f6f9;
                    margin: 0;
                    padding: 30px;
                }

                .container {
                    max-width: 1100px;
                    margin: auto;
                    background: white;
                    padding: 30px;
                    border-radius: 10px;
                    box-shadow: 0 3px 12px rgba(0, 0, 0, 0.1);
                }

                h1 {
                    text-align: center;
                    color: #333;
                }

                .search-form {
                    display: flex;
                    gap: 10px;
                    margin: 25px 0;
                }

                .search-form input {
                    flex: 1;
                    padding: 12px;
                    border: 1px solid #ccc;
                    border-radius: 5px;
                    font-size: 15px;
                }

                button {
                    padding: 12px 22px;
                    background: #007bff;
                    color: white;
                    border: none;
                    border-radius: 5px;
                    cursor: pointer;
                }

                button:hover {
                    background: #0056b3;
                }

                .clear-btn {
                    background: #6c757d;
                    text-decoration: none;
                    color: white;
                    padding: 12px 18px;
                    border-radius: 5px;
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-top: 20px;
                }

                th,
                td {
                    padding: 13px;
                    border: 1px solid #ddd;
                    text-align: left;
                }

                th {
                    background: #007bff;
                    color: white;
                }

                tr:nth-child(even) {
                    background: #f2f2f2;
                }

                .no-results {
                    text-align: center;
                    padding: 25px;
                    color: #777;
                }

                .total {
                    margin-top: 20px;
                    font-weight: bold;
                }

                @media(max-width: 650px) {
                    .search-form {
                        flex-direction: column;
                    }

                    .container {
                        padding: 15px;
                        overflow-x: auto;
                    }
                }
            </style>
        </head>

        <body>

            <div class="container">

                <h1>Student Search System</h1>

                <p>View and search registered students by name or course.</p>

                <!-- Search Form -->
                <form class="search-form" action="${pageContext.request.contextPath}/students" method="get">

                    <input type="text" name="keyword" placeholder="Enter student name or course..."
                        value="<c:out value='${keyword}'/>">

                    <button type="submit">Search</button>

                    <a class="clear-btn" href="${pageContext.request.contextPath}/students">
                        Clear
                    </a>

                </form>

                <!-- Students Table -->
                <table>

                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Full Name</th>
                            <th>Email</th>
                            <th>Age</th>
                            <th>Course</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="student" items="${students}">

                            <tr>
                                <td>
                                    <c:out value="${student.studentId}" />
                                </td>

                                <td>
                                    <c:out value="${student.fullName}" />
                                </td>

                                <td>
                                    <c:out value="${student.email}" />
                                </td>

                                <td>
                                    <c:out value="${student.age}" />
                                </td>

                                <td>
                                    <c:out value="${student.course}" />
                                </td>
                            </tr>

                        </c:forEach>

                        <c:if test="${empty students}">
                            <tr>
                                <td colspan="5" class="no-results">
                                    No students found.
                                </td>
                            </tr>
                        </c:if>

                    </tbody>

                </table>

                <div class="total