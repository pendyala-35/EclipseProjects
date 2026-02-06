package com.jdbc.dml;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DMLOperation {
	
//	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//		
//		
//		//register driver
//		Class.forName("com.mysql.cj.jdbc.Driver");
//		
//		System.out.println("driver registered");
//		
//		String url="jdbc:mysql://localhost:3306/jdbc";
//		String userName="root";
//		String password="Pmvsai9@";
//		
//		
//		//establish connection 
//		Connection connection=DriverManager.getConnection(url, userName, password);
//		
//	      Statement statement= connection.createStatement();
//	      
//	      String query="insert into jdbc_table values(1,'Mohan')";
//	      
//	      statement.executeUpdate(query);
//	      
//	      System.out.println("Inserted data...");
//		
//	}
	public static void main(String[] args) {
				int i = 0;
				boolean t = true;
				boolean f = false, b;
				b = (t || ((i++) == 0));
				b = (f || ((i+=2) > 0));
				System.out.println(i);		
			}
		
}
