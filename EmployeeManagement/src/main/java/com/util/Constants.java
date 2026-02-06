package com.util;

public class Constants {
	
	public static final String url="jdbc:mysql://localhost:3306/webprojects";
	public static final String username="root";
	public static final String password="Pmvsai9@";
	public static final String INSERT_USER="insert into users values(?,?)";
	public static final String SELECT_USER="select * from users where email=?";
	public static final String GET_ALL_EMPLOYEES="select * from employees";
	public static final String ADD_EMPLOYEE="insert into employees (name,age,email,phone_num,salary) values(?,?,?,?,?)";
	public static final String DELETE_EMPLOYE="delete from employees where empId=?";
	public static final String GET_EMPLOYEE="select * from employees where empId=?";
	public static final String UPDATE_EMPLOYEE="update employees set name=?,age=?, email=?,phone_num=?,salary=? where empId=?";

}
