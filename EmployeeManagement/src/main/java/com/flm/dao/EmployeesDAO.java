package com.flm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.flm.model.Employees;
import com.util.Constants;
import com.util.DBConnector;

public class EmployeesDAO {
	
	public List<Employees> getAllEmployees() {
		List<Employees> empList=new ArrayList<Employees>();
		
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(Constants.GET_ALL_EMPLOYEES);
			ResultSet resultSet = preparedStatement.executeQuery();
			while(resultSet.next()) {
			int empId = resultSet.getInt(1);
			String name = resultSet.getString(2);
			int age=resultSet.getInt(3);
			String email =resultSet.getString(4);
			String phone_num =resultSet.getString(5);
			double salary=resultSet.getDouble(6);
			
			Employees employee=new Employees(empId, name, age, email, phone_num, salary);
			empList.add(employee);
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return empList;
	}
	public void addEmployee(Employees employees) {
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.ADD_EMPLOYEE);
			statement.setString(1, employees.getName());
			statement.setInt(2, employees.getAge());
			statement.setString(3, employees.getEmail());
			statement.setString(4, employees.getPhone_num());
			statement.setDouble(5, employees.getSalary());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void deleteEmployee(int id) {
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.DELETE_EMPLOYE);
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public Employees getEmployee(int empId) {
		      Employees employee=null;
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_EMPLOYEE);
			statement.setInt(1, empId);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				String name = resultSet.getString(2);
				int age=resultSet.getInt(3);
				String email =resultSet.getString(4);
				String phone_num =resultSet.getString(5);
				double salary=resultSet.getDouble(6);
				
				 employee=new Employees(empId, name, age, email, phone_num, salary);
				}
				return employee;
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return employee;
		
	}
	public void updateEmployee(Employees emp) {
		
		try {
			Connection connection = DBConnector.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_EMPLOYEE);
			statement.setString(1, emp.getName());
			statement.setInt(2, emp.getAge());
			statement.setString(3,emp.getEmail());
			statement.setString(4, emp.getPhone_num());
			statement.setDouble(5, emp.getSalary());
			statement.setInt(6, emp.getEmpId());
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
