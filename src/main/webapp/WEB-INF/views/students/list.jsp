<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Students</title>
</head>
<body>

<h2>Student List</h2>




<form action="${pageContext.request.contextPath}/students" method="get">


<label for="search">Search Students:</label>




<input type="text" id="search" name="search" value="${fn:escapeXml(searchKeyword)}" placeholder="Enter name or roll number"
				maxlength="100">
				
				
<button type="submit">
	Search
</button>



<a href="${pageContext.request.contextPath}/students">
	Clear
</a>


</form>

<br>






<c:choose>

<c:when test="${empty students}">
		<p>No Students Found</p>
</c:when>

<c:otherwise>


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
				<td><c:out value="${student.id}"/></td>
				<td><c:out value="${student.rollNumber}"/></td>
				<td><c:out value="${student.name}"/></td>
				<td><c:out value="${student.email}"/></td>
				<td><c:out value="${student.course}"/></td>
				<td><c:out value="${student.age}"/></td>
				<td>
					<c:if test="${sessionScope.loggedInUser.role eq 'ADMIN'}">
					<a href="${pageContext.request.contextPath}
					/edit-student?id=${student.id}">
							Edit
					</a>
					|
					<form action="${pageContext.request.contextPath}/delete-student" method="post"
						style="display:inline;">
						
						<input type="hidden" name="id" value="${student.id}">
						
						<input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
						
						
						<button type="submit" onclick="return confirm('Delete this student?');">
							Delete
						</button>
						
						</form>
					</c:if>
				</td>
			</tr>
	</c:forEach>
	
	</table>
	
</c:otherwise>


</c:choose>


<br>



<a href="${pageContext.request.contextPath}/dashboard">
	Back to Dashboard
</a>








</body>
</html>