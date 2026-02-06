package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Here I will write the connection and statement details from here I will call at required locations 
public class JDBC_Utility_class {
	
	Connection connection=null;
	
	public Connection getConnection() throws SQLException {
		
		if(connection==null) {
			connection=DriverManager.getConnection(JDBC_details_user.url, JDBC_details_user.username,JDBC_details_user.password);
		}
		return connection;
	}

}
