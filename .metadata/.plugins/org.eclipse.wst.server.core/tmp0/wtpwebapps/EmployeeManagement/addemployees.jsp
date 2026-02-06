<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1 style="text-align: center;font-size: 50px; color: red">Employee Management Application</h1>
<marquee style="color: red;background-color: yellow; font-style: italic;">Welcome to the employee management admin portal</marquee>

<div align="center">
<h2> Add Employee</h2>
<form action="addemployee" method="post" >
<label for="name"> Name :</label>
<input type="text" name="name" placeholder="Enter your name"><br><br>
<label for="age"> Age :</label>
<input type="number" name="age" placeholder="Enter your age"><br><br>
<label for="email"> Email :</label>
<input type="email" name="email" placeholder="Enter your email"><br><br>
<label for="phone_num"> Phone_num :</label>
<input type="number" name="phone_num" placeholder="Enter your phone number"><br><br>
<label for="Salary"> Salary :</label>
<input type="number" name="salary" placeholder="Enter your salary"><br><br>
<input type="submit" value="Add"><br><br>

</form>
</div>

</body>
</html>