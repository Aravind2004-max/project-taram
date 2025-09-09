package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Jdbc {
	
	public static Connection getConnection() {
		final String url = "jdbc:mysql://localhost:3306/taram";
		final String user = "root";
		final String pass = "root";
		
		// creating connection for DB
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url,user,pass);
			System.out.println("DB connected ");
			return con;
		}catch(SQLException e) {
			e.printStackTrace();
			throw new RuntimeException("error in db connection : "+ e.getLocalizedMessage());
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			throw new RuntimeException("error in db connection : "+ e.getLocalizedMessage());
		}
	}
}
