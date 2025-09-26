package com.vemu.college.servlet;

import com.vemu.college.dao.StudentDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/student/signup")
public class StudentSignupServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String pass = request.getParameter("password");
        if(StudentDAO.register(name, email, pass)){
            response.sendRedirect("student-login.jsp?signup=success");
        } else {
            request.setAttribute("error", "Signup failed. Try again.");
            request.getRequestDispatcher("student-signup.jsp").forward(request, response);
        }
    }
}
