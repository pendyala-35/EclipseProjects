package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_DML_update_delete {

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
				
				String query="update Customers set city='Kakinada' where CustomerID=2";
				
				statement.executeUpdate(query);

	}

}
