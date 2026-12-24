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

<p>Application: 
		${applicationScope.applicationName}
</p>

<h3>Application Statistics</h3>

<p>Active Sessions:
		${applicationScope.activeSessions}
</p>


<p>Authenticated Sessions:
		${applicationScope.authenticatedSessions}
</p>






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

<a href="${pageContext.request.contextPath}/add-student-form">
	Add Students
</a>

<br><br>

<form action="${pageContext.request.contextPath}/logout"
method="post">
	<input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
	
	<button type="submit">
		Logout
	</button>
</form>











</body>
</html>