<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
</head>
<body>

<h2>Edit Student</h2>


<form action="${pageContext.request.contextPath}/edit-student" method="post">



<input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">


<input type="hidden" name="id" value="${student.id}">

RollNumber:
<input type="text" name="rollNumber" value="${student.rollNumber}">

<br><br>

Name:
<input type="text" name="name" value="${student.name}">

<br><br>


Email: 
<input type="email" name="email" value="${student.email}">

<br><br>


Course:
<input type="text" name="course" value="${student.course}">

<br><br>


Age:
<input type="number" name="age" value="${student.age}">

<br><br>


<button type="submit">
	Update Student
</button>







</form>





</body>
</html>