package com.jdbc.dml;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DMLOperationPractice {
	
	public static void main(String[] args) {
		
		//create driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver registered");
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		//Establish connection
		
		String url="jdbc:mysql://localhost:3306/flm_database";
		String username="root";
		String password="Pmvsai9@";
		
	    try {
	    	Connection connection= DriverManager.getConnection(url, username, password);
	    	System.out.println("Connecton established");
	        //Create statement
	    	Statement statement=connection.createStatement();
	    	//String query="insert into employees values (3,'Sai','sai@gmail.com')";
	    	//statement.executeUpdate(query);
	    	
	    	//String query1="insert into employees values (4,'Teja','teja@gmail.com')";
	    	//statement.executeUpdate(query1);
	    	
//	    	String query3="update employees set name='Mohan sai' where empId=1";
//	    	statement.executeUpdate(query3);
	    	
	    	String query4="Delete from employees where empid=4";
	    	statement.executeUpdate(query4);
	    	System.out.println("Data updated");
		    
	    }
	    catch(Exception e) {
			System.out.println(e);
		}
	    
	    
	    
	
	   
		
		
	}

}
