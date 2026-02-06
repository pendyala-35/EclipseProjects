package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.flm.dao.UserDAO;
import com.flm.model.User;
import com.util.Constants;
import com.util.DBConnector;


@WebServlet("/login")
public class Login extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
         String email = request.getParameter("email");
         String password = request.getParameter("password");
         
         User user=new User(email,password);
         UserDAO dao=new UserDAO();
         
         boolean isValid=dao.validateUser(user);
         if(isValid) {
        	 HttpSession session = request.getSession();
        	 String name= user.getEmail().split("@")[0].toUpperCase();
        	 session.setAttribute("name",name);
        	 RequestDispatcher requestDispatcher = request.getRequestDispatcher("employees");
    		 requestDispatcher.forward(request, response);
         }
         else {
		 RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.html");
		 requestDispatcher.forward(request, response);
		 
         }
			
	}

}
