package com.repo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	
	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
		Connection  con=null;
		try {
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/registration", "root", "root");
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		return con;
	}
}
