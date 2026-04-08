package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.dao.Gymdao;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {

    private Gymdao dao;

    public void init() {
        dao = new Gymdao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        boolean result = dao.register(
                request.getParameter("name"),
                Integer.parseInt(request.getParameter("age")),
                request.getParameter("gym"),
                request.getParameter("experience"),
                request.getParameter("workoutTime"),
                request.getParameter("frequency"),
                request.getParameter("goals"),
                request.getParameter("trainingStyle"),
                request.getParameter("username"),
                request.getParameter("password")
        );

        if (result) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("error", "Registration Failed");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}