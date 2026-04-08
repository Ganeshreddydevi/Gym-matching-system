package com.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.dao.Matchrequestdao;
import com.dto.Gym;


@WebServlet("/sendMatch")
public class SendMatchServlet extends HttpServlet {

    private Matchrequestdao dao;

    public void init() {
        dao = new Matchrequestdao();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("login.jsp");
            return;
        }

        Gym user = (Gym) session.getAttribute("user");

        int receiverId = Integer.parseInt(request.getParameter("receiverId"));

        boolean result = dao.sendRequest(user.getId(), receiverId);

        System.out.println("Insert Result: " + result);

        response.sendRedirect("dashboard");
    }
}