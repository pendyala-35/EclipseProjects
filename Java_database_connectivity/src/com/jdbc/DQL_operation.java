package com.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//Here in DQL operation we will perform select operation
public class DQL_operation {
	
	public static void main(String[] args) {
		
		JDBC_Utility_class class1=new JDBC_Utility_class();
		try {
			Connection connection = class1.getConnection();
			Statement statement = connection.createStatement();
			String query="select * from Customers";
			
			ResultSet resultSet = statement.executeQuery(query);
			
			while(resultSet.next()) {
				int id=resultSet.getInt(1);
				String fName=resultSet.getString(2);
				String lName=resultSet.getString(3);
				String add=resultSet.getString(4);
				String city=resultSet.getString(5);
				
				System.out.println(id+" "+fName+" "+lName+" "+add+"  "+city);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
