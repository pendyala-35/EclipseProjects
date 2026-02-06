package com;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/signin")
public class Signin extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("username");
		String pass= request.getParameter("password");
		
		
		    //Using request scope
//	        request.setAttribute("name", name);
//		    request.setAttribute("pass", pass);
		     
		     //using session scope
//		     HttpSession session = request.getSession();
//		     session.setAttribute("name",name);
//		     session.setAttribute("pass", pass);
		
		   //Application scope or server scope
		 ServletContext servletContext = request.getServletContext();
		 servletContext.setAttribute("name", name);
		 servletContext.setAttribute("pass", pass);
		     
		     
        
        RequestDispatcher requestDispatcher = request.getRequestDispatcher("result.jsp");
        requestDispatcher.forward(request, response);
	}

	

}
