package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.dao.Gymdao;
import com.dto.Gym;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private Gymdao dao;

    public void init() {
        dao = new Gymdao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Gym g = dao.login(
                request.getParameter("username"),
                request.getParameter("password")
        );

        if (g != null) {

            HttpSession session = request.getSession();
            session.setAttribute("user", g);
            response.sendRedirect("dashboard");

        } else {

            request.setAttribute("error", "Invalid Username or Password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
