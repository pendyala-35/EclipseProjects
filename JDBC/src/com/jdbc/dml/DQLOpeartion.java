package com.jdbc.dml;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.util.JDBCUtil;

public class DQLOpeartion {
	public static void main(String[] args) {
		
		try {
		JDBCUtil jdbcUtil=new JDBCUtil();
		Connection connection= jdbcUtil.getConnection();
		
		Statement statement=connection.createStatement();
		
		String query="Select * from employees";
		ResultSet rs= statement.executeQuery(query);
		
		System.out.println("id"+"\t"+"mail"+"\t"+"\t"+"salary");
		
		while(rs.next()) {
			  int id=rs.getInt(1);
			  String email=rs.getString(2);
			  double salary=rs.getDouble(3);
			  
			  System.out.println(id+"\t"+email+"\t"+salary);
		}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
	}

}
