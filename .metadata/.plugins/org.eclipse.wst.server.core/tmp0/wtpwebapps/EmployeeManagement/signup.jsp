<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sign in page</title>
</head>
<body>
<h1 style="text-align: center;font-size: 50px;color: red">Employee Management Application</h1>
<marquee style="color: red;background-color: yellow; font-style: italic;">Welocme to the employee management application</marquee>
<div align="center">
<h2>Sign Up</h2>
<form action="signup" method="post">
<label for="email"> Email :</label>
<input type="email" name="email" placeholder="enter your emial"><br><br>
<label for="password"> Password :</label>
<input type="text" name="password" placeholder="enter your password"><br><br>
<label for="conform_password"> Conform password :</label>
<input type="text" name="conform_password" placeholder="enter your conform password"><br><br> 
<input type="submit" value="Sign Up">
</form>
<h4>If you are already registered please log in</h4><br>
<a href="index.html"> Log in</a>
</div>

</body>
</html>