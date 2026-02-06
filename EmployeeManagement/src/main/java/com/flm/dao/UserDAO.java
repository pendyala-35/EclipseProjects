package com.flm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.flm.model.User;
import com.util.Constants;
import com.util.DBConnector;

public class UserDAO {
	
	public void saveUser(User user) {
		Connection connection;
		try {
			connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.INSERT_USER);
			
			statement.setString(1,user.getEmail());
			statement.setString(2, user.getPassword());
			
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}
	public boolean validateUser(User user) {
		
		
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.SELECT_USER);
			statement.setString(1, user.getEmail());
			ResultSet resultSet = statement.executeQuery();
			String email=null;
			String password=null;
			while (resultSet.next()) {
		         email=resultSet.getString(1);
				 password=resultSet.getString(2);
			}
			return (user.getEmail().equals(email))&&( user.getPassword().equals(password));
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
}


