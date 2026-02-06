package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.UserEntity;
import com.util.Constants;
import com.util.DBConnector;

public class UserDAO {
	
	public void saveUser(UserEntity userEntity)  {
		Connection connection;
		 try {
		  connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.INSERT_USER);
			statement.setString(1, userEntity.getUserEmail());
			statement.setString(2, userEntity.getUserPassword());
			statement.executeUpdate();
			
		 } catch (ClassNotFoundException | SQLException e ) {
			e.printStackTrace();
		 }
	}
	
	public boolean validateUser(UserEntity userEntity) {
		
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.SELECT_USER);
			statement.setString(1, userEntity.getUserEmail());
			ResultSet resultSet = statement.executeQuery();
			String email=null;
			String password=null;
			while(resultSet.next()) {
				email=resultSet.getString(1);
				password=resultSet.getString(2);
			}
			 return userEntity.getUserEmail().equals(email) && userEntity.getUserPassword().equals(password);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
		
	}
	
	

}
