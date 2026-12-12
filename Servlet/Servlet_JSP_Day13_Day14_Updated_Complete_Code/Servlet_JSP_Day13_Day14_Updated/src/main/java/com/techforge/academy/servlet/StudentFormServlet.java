package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import com.techforge.academy.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/student-form")
public class StudentFormServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idText = request.getParameter("id");

        if (idText != null && !idText.isBlank()) {
            try {
                int id = Integer.parseInt(idText);
                Student student = studentDAO.findById(id);
                if (student == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Student not found.");
                    return;
                }
                request.setAttribute("student", student);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid student ID.");
                return;
            } catch (Exception e) {
                throw new ServletException("Could not load student for editing.", e);
            }
        }

        request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email"));
        String course = trim(request.getParameter("course"));
        String ageText = trim(request.getParameter("age"));
        String action = trim(request.getParameter("action"));

        try {
            int age = Integer.parseInt(ageText);
            if (isBlank(fullName) || isBlank(email) || isBlank(course) || age < 1 || age > 120) {
                throw new IllegalArgumentException("Please enter a name, email, course and age from 1 to 120.");
            }

            if ("update".equals(action)) {
                int studentId = Integer.parseInt(request.getParameter("studentId"));
                Student student = new Student(studentId, fullName, email, age, course);
                if (!studentDAO.update(student)) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "No student was updated. Check the ID.");
                    return;
                }
            } else {
                Student student = new Student(0, fullName, email, age, course);
                if (!studentDAO.insert(student)) {
                    throw new ServletException("Insert did not create a database row.");
                }
            }

            response.sendRedirect(request.getContextPath() + "/students?message=saved");
        } catch (IllegalArgumentException e) {
            request.setAttribute("error", "Please enter a valid age and complete all fields.");
            request.setAttribute("formFullName", fullName);
            request.setAttribute("formEmail", email);
            request.setAttribute("formAge", ageText);
            request.setAttribute("formCourse", course);
            request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(
                    "Could not save student. Check the MySQL connection, table columns and duplicate email.", e);
        }
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
