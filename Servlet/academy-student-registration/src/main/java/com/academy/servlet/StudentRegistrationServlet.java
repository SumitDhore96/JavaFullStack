package com.academy.servlet;

import com.academy.dao.StudentDAO;
import com.academy.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class StudentRegistrationServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String ageValue = request.getParameter("age");
        String course = request.getParameter("course");

        // Remove leading and trailing spaces
        fullName = fullName == null ? "" : fullName.trim();
        email = email == null ? "" : email.trim();
        ageValue = ageValue == null ? "" : ageValue.trim();
        course = course == null ? "" : course.trim();

        // Validate required fields
        if (fullName.isEmpty() ||
            email.isEmpty() ||
            ageValue.isEmpty() ||
            course.isEmpty()) {

            request.setAttribute("error",
                    "All fields are required.");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);

            return;
        }

        // Validate age
        int age;

        try {

            age = Integer.parseInt(ageValue);

        } catch (NumberFormatException e) {

            request.setAttribute("error",
                    "Age must be a valid number.");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);

            return;
        }

        if (age < 16 || age > 100) {

            request.setAttribute("error",
                    "Age must be between 16 and 100.");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);

            return;
        }

        // Create Student object
        Student student = new Student(
                fullName,
                email,
                age,
                course
        );

        // Insert into database
        try {

            boolean inserted = studentDAO.addStudent(student);

            if (inserted) {

                response.sendRedirect(
                        request.getContextPath() + "/students?registered=1"
                );

            } else {

                request.setAttribute("error",
                        "Student registration failed.");

                request.getRequestDispatcher("/register.jsp")
                       .forward(request, response);
            }

        } catch (SQLException e) {

            getServletContext().log(
                    "Database error during student registration", e);

            request.setAttribute("error",
                    "Database error. Please try again.");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
        }
    }
}