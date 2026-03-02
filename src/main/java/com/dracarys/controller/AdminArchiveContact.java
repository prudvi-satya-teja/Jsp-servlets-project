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

@WebServlet("/admin/contact/archive")
public class AdminArchiveContact extends HttpServlet {

    protected void doGet(HttpServletRequest request, 
    		HttpServletResponse response)throws ServletException, IOException {

        String idParameter = request.getParameter("id");

        if (idParameter != null) {
            int id = Integer.parseInt(idParameter);
            ContactRequestDao contactRequestDao = new ContactRequestDao();
            contactRequestDao.archiveRequest(id);
            
			List<ContactRequest> activeRequests = 
					contactRequestDao.fetchActiveRequests();
			List<ContactRequest> archivedRequests = 
					contactRequestDao.fetchArchivedRequests();
			
			request.setAttribute("activeRequests", activeRequests);
			request.setAttribute("archivedRequests", archivedRequests);
			response.sendRedirect(request.getContextPath() 
					+ "/admin/contactus/requests");
			return;
        }
        response.sendRedirect(request.getContextPath() 
        		+ "/admin/contactus/requests");
    }
}