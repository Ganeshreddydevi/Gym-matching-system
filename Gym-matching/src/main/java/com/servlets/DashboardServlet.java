package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.dao.Gymdao;
import com.dto.Gym;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private Gymdao dao;

    public void init() {
        dao = new Gymdao();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Gym user = (Gym) session.getAttribute("user");

        request.setAttribute("users", dao.getAllUsersExcept(user.getId()));

        request.getRequestDispatcher("dashboard.jsp")
               .forward(request, response);
    }
}