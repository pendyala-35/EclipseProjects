package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.awt.Dialog;
import java.io.IOException;

import com.dao.AdminDAO;
import com.model.AdminEntity;


@WebServlet("/adminsignup")
public class AdminSignup extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String adminEmail = request.getParameter("email");
		String adminPassword = request.getParameter("password");
		String adminConform_password = request.getParameter("conform_password");
		
		AdminEntity adminEntity=new AdminEntity(adminEmail, adminPassword);
		AdminDAO adminDAO=new AdminDAO();
		adminDAO.saveAdmin(adminEntity);
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("admin.jsp");
		requestDispatcher.forward(request, response);
	}

}
