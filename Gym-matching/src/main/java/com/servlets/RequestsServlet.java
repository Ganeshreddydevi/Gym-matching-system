package com.servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.dao.Matchrequestdao;
import com.dto.Gym;
import com.dto.Matchrequest;

@WebServlet("/requests")
public class RequestsServlet extends HttpServlet {

    private Matchrequestdao dao;

    public void init() {
        dao = new Matchrequestdao();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Gym user = (Gym) session.getAttribute("user");

        List<Matchrequest> received = dao.getRequests(user.getId());
        List<Matchrequest> sent = dao.getSentRequests(user.getId());

        request.setAttribute("receivedRequests", received);
        request.setAttribute("sentRequests", sent);

        request.getRequestDispatcher("requests.jsp")
               .forward(request, response);
    }
}