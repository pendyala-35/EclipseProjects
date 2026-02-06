package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import com.dao.UserDAO;
import com.model.UserEntity;


@WebServlet("/usersignup")
public class UserSignup extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userEmail = request.getParameter("email");
		String userPassword = request.getParameter("password");
		String userConform_password = request.getParameter("conform_password");
		UserEntity userEntity=new UserEntity(userEmail, userPassword);
		UserDAO userDAO=new UserDAO();
		userDAO.saveUser(userEntity);
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("user.jsp");
		requestDispatcher.forward(request, response);
	}

}
