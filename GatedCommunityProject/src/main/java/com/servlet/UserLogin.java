package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.dao.UserDAO;
import com.model.UserEntity;


@WebServlet("/userlogin")
public class UserLogin extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userEmail = request.getParameter("email");
		String userPassword = request.getParameter("password");
		
		UserEntity userEntity=new UserEntity(userEmail, userPassword);
		UserDAO userDAO=new UserDAO();
		
		boolean validateUser = userDAO.validateUser(userEntity);
		if(validateUser) {
			HttpSession session = request.getSession();
			String name= userEntity.getUserEmail().split("@")[0].toUpperCase();
			session.setAttribute(userEmail, name);
			
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("userComplaint");
			requestDispatcher.forward(request, response);
		}
		else {
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("user.jsp");
			requestDispatcher.forward(request, response);
		}
	}

}
