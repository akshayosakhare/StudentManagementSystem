<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session = "false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>

<h2>Student Management System Login</h2>

<form action="${pageContext.request.contextPath}/login" method="post">


Username: 
<input type="text" name="username" required>

<br><br>

Password: 
<input type="password" name="password" required>

<br><br>


<button type="submit">
	Login
</button>



</form>




<p style="color:red;">
	${error}
</p>




</body>
</html>