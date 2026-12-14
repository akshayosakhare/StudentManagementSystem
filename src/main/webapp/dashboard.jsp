<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
</head>
<body>

<h2>Dashboard</h2>


<p>
	Welcome,
	${loggedInUser.username}
</p>


<p>
	Role: 
	${loggedInUser.role}
</p>


<hr>



<a href="${pageContext.request.contextPath}/students">
	View Students
</a>

<br><br>

<a href="${pageContext.request.contextPath}/students/add.jsp">
	Add Students
</a>

<br><br>

<a href="${pageContext.request.contextPath}/logout.jsp">
	Logout
</a>











</body>
</html>