package com.pahanaedu.controller;

import com.pahanaedu.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.pahanaedu.service.AuthService;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("user") != null) {
            // ✅ forward to dashboard JSP
            request.getRequestDispatcher("/jsp/dashboard.jsp").forward(request, response);
        } else {
            // ✅ redirect to LoginServlet, not JSP
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
