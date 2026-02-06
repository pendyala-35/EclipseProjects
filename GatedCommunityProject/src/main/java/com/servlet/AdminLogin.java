package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.dao.AdminDAO;
import com.model.AdminEntity;

@WebServlet("/adminlogin")
public class AdminLogin extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String adminEmail = request.getParameter("email");
		String adminPassword = request.getParameter("password");
		
		AdminEntity adminEntity=new AdminEntity(adminEmail, adminPassword);
		AdminDAO adminDAO=new AdminDAO();
		
		boolean validateAdmin = adminDAO.validateAdmin(adminEntity);
		if(validateAdmin) {
			HttpSession session = request.getSession();
			String adminname=adminEntity.getAdminEmail().split("@")[0].toUpperCase();
			session.setAttribute(adminEmail, adminname);
			
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("adminComplaint");
			requestDispatcher.forward(request, response);
		}
		else {
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("admin.jsp");
			requestDispatcher.forward(request, response);
		}
	}

}
