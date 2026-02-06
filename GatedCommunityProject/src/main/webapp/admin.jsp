<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin login page</title>
</head>
<body style="background-color: lightblue; margin: 0; padding: 0">
<h1 style="text-align: center;font-size: 50px; color: red">Mohan's Gated Community </h1>
<marquee  style="color: red;background-color: yellow; font-style: italic; font-size: 20px; font-weight: 10px" scrollamount="12">Welcome to the Mohan's Gated Community complaint tracker application</marquee>

<div align="center">
<h2>Welcome to the admin login</h2>
<form action="adminlogin" method="post" >
<label for="email"> Email :</label>
<input type="email" name="email" placeholder="Enter your email"><br><br>
<label for="password"> Password :</label>
<input type="password" name="password" placeholder="Enter your password"><br><br>
<input type="submit" value="Login" style="background-color: green; border-radius: 10px; color: white;"><br><br>
</form>
<p>Are you new user?</p>  <button style="background-color: blue;  text-align: center; color: white; border-radius:4px; "><a href="adminsignup.jsp" style="color: white;text-decoration: none;">Sign Up</a></button>
<p>Redirect to home page</p><button style="background-color: yellow; border-radius: 4px; "><a href="index.html" style="text-decoration: none;color: red; ">Home page</a></button>

</div>


</body>
</html>