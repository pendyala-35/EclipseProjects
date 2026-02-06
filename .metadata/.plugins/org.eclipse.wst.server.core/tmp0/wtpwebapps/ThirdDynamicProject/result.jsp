<%@page import="java.awt.geom.Path2D"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Result1 page</title>
</head>
<body>

<!-- Below lines are commented
<h1>name : <%= request.getAttribute("name") %></h1>
<h1> password :<%= request.getAttribute("pass") %></h1>
  -->

<!-- Below lines are commeneted
<h1>Name : <%= session.getAttribute("name") %></h1>
<h1>Password : <%=  session.getAttribute("pass") %></h1>
 -->

<h1>  Name: <%= application.getAttribute("name") %></h1>
<h1>  Password: <%= application.getAttribute("pass") %></h1>

</body>
</html>