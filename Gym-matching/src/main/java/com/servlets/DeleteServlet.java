package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.dao.Gymdao;
import com.dto.Gym;

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {

	private Gymdao dao;

	public void init() {
		dao = new Gymdao();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		Gym user = (Gym) session.getAttribute("user");

		dao.deletegymuser(user.getId());

		session.invalidate();

		response.sendRedirect("register.jsp");
	}
}