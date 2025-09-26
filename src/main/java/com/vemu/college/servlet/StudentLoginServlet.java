package com.vemu.college.servlet;

import com.vemu.college.dao.StudentDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/student/login")
public class StudentLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String pass = request.getParameter("password");
        if(StudentDAO.login(email, pass)){
            request.getSession().setAttribute("student", email);
            response.sendRedirect("documents.jsp");
        } else {
            request.setAttribute("error", "Invalid student credentials.");
            request.getRequestDispatcher("student-login.jsp").forward(request, response);
        }
    }
}
