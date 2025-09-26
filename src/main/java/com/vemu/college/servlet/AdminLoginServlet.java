package com.vemu.college.servlet;

import com.vemu.college.dao.AdminDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/admin-login")
public class AdminLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        if(AdminDAO.validate(user, pass)){
            request.getSession().setAttribute("admin", "true");
            response.sendRedirect("admin-upload.jsp");
        } else {
            request.setAttribute("error", "Invalid admin credentials.");
            request.getRequestDispatcher("admin-login.jsp").forward(request, response);
        }
    }
}
