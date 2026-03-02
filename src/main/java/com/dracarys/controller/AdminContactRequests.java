package com.dracarys.controller;

import java.io.IOException;
import java.util.List;

import com.dracarys.dao.ContactRequestDao;
import com.dracarys.model.ContactRequest;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/contactus/requests")
public class AdminContactRequests  extends HttpServlet {

	protected void doGet(HttpServletRequest request, 
			HttpServletResponse response) throws IOException, ServletException {

		if (request.getSession().getAttribute("admin") != null) {

			ContactRequestDao contactRequestDao = new ContactRequestDao();
			List<ContactRequest> activeRequests = 
					contactRequestDao.fetchActiveRequests();
			List<ContactRequest> archivedRequests = 
					contactRequestDao.fetchArchivedRequests();
			
			request.setAttribute("activeRequests", activeRequests);
			request.setAttribute("archivedRequests", archivedRequests);
			RequestDispatcher rd = request.
					getRequestDispatcher("/admin/contactus/requests.jsp");
			rd.forward(request, response);	
			return;
		}
		else {
			response.sendRedirect(request.getContextPath()+"/admin/login");
		}
	}
}