package com.dracarys.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.dracarys.model.Admin;

public class AdminDao {

	public AdminDao() {
	}

	public boolean isAdmin(Admin admin) {
		try {
			Connection connection = DatabaseConnection.getDatabaseConnection();
			String query = "select * from admin where username = ? "
					+ "and password = ?";

			PreparedStatement preparedStatement = connection.
					prepareStatement(query);
			preparedStatement.setString(1, admin.getUsername());
			preparedStatement.setString(2, admin.getPassword());
			ResultSet resultSet = preparedStatement.executeQuery();

			boolean isAdmin = false;
			if (resultSet.next()) {
				isAdmin = true;
			}
			preparedStatement.close();
			connection.close();
			
			return isAdmin;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("SQL Exception : " + e.getMessage());
		}

		return false;
	}

}
