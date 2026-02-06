<%@ page language="java" import="java.util.*, com.flm.model.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Welcome :<%= session.getAttribute("name") %></h1>

<a href="addemployees.jsp">Add new employees here</a>
<br><br>
<table border="1">
<tr>
<th>Employee Id</th>
<th>Name</th>
<th>Age</th>
<th>Email</th>
<th>Phone number</th>
<th>Salary</th>
<th>Delete</th>
<th>Update</th>
</tr>
<% List<Employees> emplist= (List<Employees>) request.getAttribute("emplist"); 
for(Employees emp: emplist){
%>
<tr>
<td><%= emp.getEmpId() %></td>
<td><%= emp.getName()%></td>
<td><%= emp.getAge() %></td>
<td><%= emp.getEmail()%></td>
<td><%= emp.getPhone_num() %></td>
<td><%= emp.getSalary() %></td>
<td><a href="delete?id=<%= emp.getEmpId() %>">Delete</a></td>
<td><a href="update.jsp?id=<%= emp.getEmpId()%>">Update</a></td>
</tr>

<%} %>
</table>
<br><br>
<a href="index.html"> Go to login page</a>
</body>
</html>