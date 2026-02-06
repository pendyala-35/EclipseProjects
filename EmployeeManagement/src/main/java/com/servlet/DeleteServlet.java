package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.flm.dao.EmployeesDAO;


@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		   int empId =Integer.parseInt(request.getParameter("id"));
		   EmployeesDAO dao=new EmployeesDAO();
		   dao.deleteEmployee(empId);
		   
		   RequestDispatcher requestDispatcher = request.getRequestDispatcher("employees");
		   requestDispatcher.forward(request, response);
	}

}
