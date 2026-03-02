package com.dracarys.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.dracarys.model.ContactRequest;
import java.util.*;
	
public class ContactRequestDao {
	public void addContactRequest(ContactRequest contactRequest) {
		try {
			Connection connection = DatabaseConnection.getDatabaseConnection();
			String query = "insert into "
					+ "contact_requests(full_name, email, message) "
					+ "values(?,?,?)";

			PreparedStatement preparedStatement = connection.
					prepareStatement(query);
			preparedStatement.setString(1, contactRequest.getFullname());
			preparedStatement.setString(2, contactRequest.getEmail());
			preparedStatement.setString(3, contactRequest.getMessage());

			preparedStatement.executeUpdate();
			preparedStatement.close();
			connection.close();
			System.out.println("request is inserted");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("SQL Exception : " + e.getMessage());
		}
	}
	
	public List<ContactRequest> fetchActiveRequests() {
		try {
			
			Connection connection = DatabaseConnection.getDatabaseConnection();
			String query = "select * "
					+ "from contact_requests "
					+ "where status='active'";

			PreparedStatement preparedStatement = connection.
					prepareStatement(query);

			ResultSet resultSet = preparedStatement.executeQuery();
			List<ContactRequest> activeRequests = new ArrayList<>();
			while(resultSet.next()) {
				int id = resultSet.getInt("id");
				String fullname = resultSet.getString("full_name");
				String email = resultSet.getString("email");
				String message = resultSet.getString("message");
				String status = resultSet.getString("status");
				String createdAt = resultSet.getString("created_at");
				String updatedAt = resultSet.getString("UpdatedAt");
				
				ContactRequest contactRequest = new ContactRequest();
				contactRequest.setId(id);
				contactRequest.setEmail(email);
				contactRequest.setMessage(message);
				contactRequest.setStatus(status);
				contactRequest.setFullname(fullname);
				contactRequest.setCreatedAt(createdAt);
				contactRequest.setUpdatedAt(updatedAt);
				activeRequests.add(contactRequest);
				
			
			}
			preparedStatement.close();
			connection.close();
			System.out.println("active requests are fetched");
			return activeRequests;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("SQL Exception : " + e.getMessage());
		}
		
		return null;
	}
	
	public List<ContactRequest> fetchArchivedRequests() {
		try {

			Connection connection = DatabaseConnection.getDatabaseConnection();
			String query = "select * "
					+ "from contact_requests "
					+ "where status='archived'";

			PreparedStatement preparedStatement = connection.
					prepareStatement(query);

			ResultSet resultSet = preparedStatement.executeQuery();
			List<ContactRequest> archivedRequests = new ArrayList<>();
			while(resultSet.next()) {
				int id = resultSet.getInt("id");
				String fullname = resultSet.getString("full_name");
				String email = resultSet.getString("email");
				String message = resultSet.getString("message");
				String status = resultSet.getString("status");
				String createdAt = resultSet.getString("created_at");
				String updatedAt = resultSet.getString("UpdatedAt");
				
				ContactRequest contactRequest = new ContactRequest();
				contactRequest.setId(id);
				contactRequest.setEmail(email);
				contactRequest.setMessage(message);
				contactRequest.setStatus(status);
				contactRequest.setFullname(fullname);
				contactRequest.setCreatedAt(createdAt);
				contactRequest.setUpdatedAt(updatedAt);
				archivedRequests.add(contactRequest);
			}
			preparedStatement.close();
			connection.close();
			System.out.println("archived requests are fetched");
			return archivedRequests;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("SQL Exception : " + e.getMessage());
		}
		return null;
	}

	public void archiveRequest(int id) {
		try {

			Connection connection = DatabaseConnection.getDatabaseConnection();
			String query = "UPDATE contact_requests "
					+ "SET status='archived' "
					+ "WHERE id = ?";

			PreparedStatement preparedStatement = connection.
					prepareStatement(query);
			preparedStatement.setInt(1, id);

			preparedStatement.executeUpdate();
			preparedStatement.close();
			connection.close();
			System.out.println("active request is archived");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("SQL Exception : " + e.getMessage());
		}
		
	}
}
