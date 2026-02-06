<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Result2 page</title>
</head>
<body>

<!-- 
<h1>name : <%= request.getAttribute("name") %></h1>
<h1> password :<%= request.getAttribute("pass") %></h1>
 -->
 
<!-- below lines are commented 
<h1>name : <%= session.getAttribute("name") %></h1>
<h1> password :<%= session.getAttribute("pass") %></h1>
 -->

<h1>  Name: <%= application.getAttribute("name") %></h1>
<h1>  Password: <%= application.getAttribute("pass") %></h1>

</body>
</html>