package com.techforge.academy.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/session-info")
public class SessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Object name = session == null ? null : session.getAttribute("enquirerName");

        request.setAttribute("message", name == null
                ? "No enquiry session. Submit the enquiry form first."
                : "Welcome back, " + name + "!");

        request.getRequestDispatcher("/WEB-INF/views/session.jsp").forward(request, response);
    }
}
