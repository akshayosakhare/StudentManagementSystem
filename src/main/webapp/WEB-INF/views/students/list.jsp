<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Students</title>
</head>
<body>

<h2>Student List</h2>



<c:if test="${empty students}">
		<p>No Students Found</p>
</c:if>


<c:if test="${not empty students}">
		table here
</c:if>



<table border="1">


	<tr>
		<th>ID</th>
		<th>RollNumber</th>
		<th>Name</th>
		<th>Email</th>
		<th>Course</th>
		<th>Age</th>
		<th>Actions</th>
	</tr>
	
	<c:forEach
			items="${students}"
			var="student">
			
			<tr>
				<td>${student.id}</td>
				<td>${student.rollNumber}</td>
				<td>${student.name}</td>
				<td>${student.email}</td>
				<td>${student.course}</td>
				<td>${student.age}</td>
				<td>
					<a href="${pageContext.request.contextPath}
					/edit-student?id=${student.id}">
					Edit
					</a>
					|
					<a href="${pageContext.request.contextPath}
					/delete-student?id=${student.id}">
					Delete
					</a>
				</td>
			</tr>
	</c:forEach>
	
</table>





</body>
</html>