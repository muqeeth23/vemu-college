package com.vemu.college.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.*;
import java.util.*;

@WebServlet("/documents-list")
public class DocumentListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pdfDir = getServletContext().getRealPath("") + "pdfs";
        File folder = new File(pdfDir);
        List<String> pdfs = new ArrayList<>();
        if (folder.exists()) {
            for (File file : folder.listFiles()) {
                if (file.getName().toLowerCase().endsWith(".pdf")) {
                    pdfs.add(file.getName());
                }
            }
        }
        request.setAttribute("docs", pdfs);
        request.getRequestDispatcher("documents.jsp").forward(request, response);
    }
}
