package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.flm.dao.EmployeesDAO;
import com.flm.model.Employees;


@WebServlet("/update")
public class UpdateServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int empId = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		int age =Integer.parseInt(request.getParameter("age")) ;
		String email = request.getParameter("email");
		String phone_num = request.getParameter("phone_num");
		double  salary = Double.parseDouble(request.getParameter("salary"));
		
		Employees emp=new Employees(empId, name, age, email, phone_num, salary);
		
		EmployeesDAO dao=new EmployeesDAO();
		dao.updateEmployee(emp);
		
		response.sendRedirect("employees");
	}

}
