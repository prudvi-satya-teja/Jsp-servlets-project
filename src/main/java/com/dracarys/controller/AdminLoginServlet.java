package com.dracarys.controller;

import java.io.IOException;

import com.dracarys.dao.AdminDao;
import com.dracarys.model.Admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, 
			HttpServletResponse response) throws IOException, ServletException {
		request.getRequestDispatcher("/admin/login.jsp")
		.forward(request, response);
	}
	
	
	protected void doPost(HttpServletRequest request, 
			HttpServletResponse response) throws IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");

		AdminDao adminDao = new AdminDao();
		Admin admin = new Admin();
		admin.setUsername(username);
		admin.setPassword(password);
		boolean isAdmin = adminDao.isAdmin(admin);

		if (isAdmin) {
			request.getSession().setAttribute("admin", username);
			response.sendRedirect(request.getContextPath() 
					 + "/admin/contactus/requests");
			return;
		}
		 response.sendRedirect(
		            request.getContextPath() + "/admin/login.jsp");

	}
}
