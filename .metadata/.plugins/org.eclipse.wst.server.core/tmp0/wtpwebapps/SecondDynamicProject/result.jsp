<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sing up completed page</title>
</head>
<body>
<%
   String name=(String)request.getAttribute("name");
   String pass=(String)request.getAttribute("password");
%>
<h4>Hi <%= name %> your sign in successful</h4>
<h4>Don't show your password :<%= pass %></h4>

</body>
</html>