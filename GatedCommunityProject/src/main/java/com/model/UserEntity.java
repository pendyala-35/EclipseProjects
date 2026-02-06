package com.model;

public class UserEntity {
	private String userEmail;
	private String userPassword;
	
	 public UserEntity() {
		 
	 }

	 public String getUserEmail() {
		 return userEmail;
	 }

	 public void setUserEmail(String userEmail) {
		 this.userEmail = userEmail;
	 }

	 public String getUserPassword() {
		 return userPassword;
	 }

	 public void setUserPassword(String userPassword) {
		 this.userPassword = userPassword;
	 }

	 @Override
	 public String toString() {
		return "UserEntity [userEmail=" + userEmail + ", userPassword=" + userPassword + "]";
	 }

	 public UserEntity(String userEmail, String userPassword) {
		super();
		this.userEmail = userEmail;
		this.userPassword = userPassword;
	 }
	 

}
