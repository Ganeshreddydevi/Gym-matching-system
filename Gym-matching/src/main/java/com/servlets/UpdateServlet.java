package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.dao.Gymdao;
import com.dto.Gym;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {

    private Gymdao dao;

    public void init() {
        dao = new Gymdao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Gym g = new Gym();

        g.setId(Integer.parseInt(request.getParameter("id")));
        g.setName(request.getParameter("name"));
        g.setAge(Integer.parseInt(request.getParameter("age")));
        g.setGym(request.getParameter("gym"));
        g.setExperience(request.getParameter("experience"));
        g.setWorkoutTime(request.getParameter("workoutTime"));
        g.setFrequency(request.getParameter("frequency"));
        g.setGoals(request.getParameter("goals"));
        g.setTrainingStyle(request.getParameter("trainingStyle"));
        g.setUsername(request.getParameter("username"));
        g.setPassword(request.getParameter("password"));

        dao.updategymuser(g);

        response.sendRedirect("dashboard");
    }
}