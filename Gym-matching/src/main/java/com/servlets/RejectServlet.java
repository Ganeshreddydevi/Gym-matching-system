package com.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.dao.Matchrequestdao;

@WebServlet("/reject")
public class RejectServlet extends HttpServlet {

    private Matchrequestdao dao;

    public void init() {
        dao = new Matchrequestdao();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        dao.updateStatus(id, "REJECTED");

        response.sendRedirect("requests");
    }
}
