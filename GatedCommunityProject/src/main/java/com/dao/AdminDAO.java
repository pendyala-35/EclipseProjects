package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.AdminEntity;
import com.util.Constants;
import com.util.DBConnector;

public class AdminDAO {
	public void saveAdmin(AdminEntity adminEntity) {
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.INSERT_ADMIN);
			statement.setString(1,adminEntity.getAdminEmail());
			statement.setString(2, adminEntity.getAdminPassword());
			statement.executeUpdate();
		
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public boolean validateAdmin(AdminEntity adminEntity) {
		
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.SELECT_ADMIN);
			statement.setString(1, adminEntity.getAdminEmail());
			ResultSet resultSet = statement.executeQuery();
			String email=null;
			String password=null;
			while(resultSet.next()) {
				email=resultSet.getString(1);
				password=resultSet.getString(2);
			}
			
			return adminEntity.getAdminEmail().equals(email)&& adminEntity.getAdminPassword().equals(password);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

}
