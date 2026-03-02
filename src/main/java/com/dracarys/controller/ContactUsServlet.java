package com.dracarys.controller;

import java.io.IOException;

import com.dracarys.dao.ContactRequestDao;
import com.dracarys.model.ContactRequest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/contactus")
public class ContactUsServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, 
			HttpServletResponse response) throws IOException, 
					ServletException {
		request.getRequestDispatcher("/contactus.jsp").forward(request, 
				response);
	}

	protected void doPost(HttpServletRequest request, 
			HttpServletResponse response) throws IOException {
		String fullname = request.getParameter("fullname");
		String email = request.getParameter("email");
		String message = request.getParameter("message");
		System.out.println("Inside contact us servlet");

		ContactRequestDao contactRequestdao = new ContactRequestDao();
		ContactRequest contactRequest = new ContactRequest();
		contactRequest.setFullname(fullname);
		contactRequest.setEmail(email);
		contactRequest.setMessage(message);
		
		contactRequestdao.addContactRequest(contactRequest);
		response.sendRedirect("contactus");
	}
	
}
