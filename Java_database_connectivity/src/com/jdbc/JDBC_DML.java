package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_DML {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		
		//Register the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver called");
		
		//Establish the connection
		
		String URL="jdbc:mysql://localhost:3306/mohan";
		String USERNAME="root";
		String PASSWORD="Pmvsai9@";
		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		
		
		//Create statement
		Statement statement = connection.createStatement();
		
		//prepare statement
		String query="insert into Customers values (2, 'Raju','Naidu', 'Kothapeta','Amalapuram')";
		
		//Execute query
		statement.executeUpdate(query);
		System.out.println("Query executed");
		
		
	}

}
