<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body style="background-color: lightblue; margin: 0; padding: 0">
<h1 style="text-align: center;font-size: 50px; color: red">Mohan's Gated Community </h1>
<marquee  style="color: red;background-color: yellow; font-style: italic; font-size: 20px; font-weight: 10px" scrollamount="12">Welcome to the Mohan's Gated Community complaint tracker application</marquee>

<div align="center">
<h2> Admin Sign Up</h2>
<form action="adminsignup" method="post">
<label for="email"> Email :</label>
<input type="email" name="email" placeholder="enter your email"><br><br>
<label for="password"> Password :</label>
<input type="text" name="password" placeholder="enter your password"><br><br>
<label for="conform_password"> Conform password :</label>
<input type="text" name="conform_password" placeholder="enter your conform password"><br><br> 
<input type="submit" value="Sign Up" style="background-color: green; border-radius: 5px; color: white;">
</form>
<h4>If you are already registered please log in</h4><br>
<button style="background-color: blue; border-radius: 2px"><a href="admin.jsp"style="text-decoration: none;color: white;"> Log in</a></button>
</div>

</body>
</html>