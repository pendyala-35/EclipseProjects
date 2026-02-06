package com.util;

public class Constants {
	
	public static final String URL="jdbc:mysql://localhost:3306/gated_community";
	public static final String USERNAME="root";
	public static final String PASSWORD="Pmvsai9@";
	public static final String INSERT_USER="insert into users values(?,?)";
	public static final String INSERT_ADMIN="insert into admin values(?,?)";
	public static final String SELECT_USER="select * from users where useremail=?";
	public static final String SELECT_ADMIN="select * from admin where adminemail=?";

}
