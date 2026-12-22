<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>
</head>
<body>

<h2>Add Student</h2>


<form action="${pageContext.request.contextPath}/add-student" method="post">



<input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">



<label>Roll Number: </label>
<input type="text" name="rollNumber">


<br><br>

<label>Name: </label>
<input type="text" name="name">


<br><br>


<label>Email: </label>
<input type="email" name="email">


<br><br>


<label>Course: </label>
<input type="text" name="course">

<br><br>

<label>Age: </label>
<input type="number" name="age">

<br><br>

<button type="submit">
	Add Student
</button>











</form>

</body>
</html>