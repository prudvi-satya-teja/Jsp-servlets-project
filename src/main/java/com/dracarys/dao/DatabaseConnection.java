package com.dracarys.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	
	public static Connection getDatabaseConnection() throws 
			ClassNotFoundException, SQLException {
		String username = "postgres";
		String password = "3495";
		String url = "jdbc:postgresql://localhost:5432/contactdb";

		Class.forName("org.postgresql.Driver");
		Connection connection = DriverManager.
				getConnection(url, username, password);
		
		return connection;
	}
}
