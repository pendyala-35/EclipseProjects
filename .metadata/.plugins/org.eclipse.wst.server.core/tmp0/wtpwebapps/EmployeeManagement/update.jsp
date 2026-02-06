<%@page import="com.flm.model.Employees"%>
<%@page import="com.flm.dao.EmployeesDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Employee</title>
</head>
<body>
<h1 style="text-align: center;font-size: 50px; color: red">Employee Management Application</h1>
<marquee style="color: red;background-color: yellow; font-style: italic;">Welcome to the employee management update page</marquee>
<%
 int empId= Integer.parseInt( request.getParameter("id"));
  EmployeesDAO dao=new EmployeesDAO();
   Employees emp= dao.getEmployee(empId);
%>

<div align="center">
<h2> Update Employee</h2>
<form action="update" method="post" >
<input type="hidden" name="id" value="<%= emp.getEmpId() %>">
<label for="name"> Name :</label>
<input type="text" name="name" placeholder="Enter your name" value="<%= emp.getName() %>"><br><br>
<label for="age"> Age :</label>
<input type="number" name="age" placeholder="Enter your age" value="<%= emp.getAge() %>"><br><br>
<label for="email"> Email :</label>
<input type="email" name="email" placeholder="Enter your email" value="<%= emp.getEmail() %>"><br><br>
<label for="phone_num"> Phone_num :</label>
<input type="number" name="phone_num" placeholder="Enter your phone number" value="<%= emp.getPhone_num() %>"><br><br>
<label for="Salary"> Salary :</label>
<input type="number" name="salary" placeholder="Enter your salary" value="<%= emp.getSalary() %>" ><br><br>
<input type="submit" value="Update"><br><br>

</form>
</div>

</body>
</html>