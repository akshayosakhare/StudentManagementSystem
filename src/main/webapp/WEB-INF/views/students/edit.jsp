<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
</head>
<body>

<h2>Edit Student</h2>


<c:if test="${not empty errors}">
	<div style="color:red;">
		
		<strong>Please correct the following errors:</strong>
		
			<ul>
			
				<c:forEach var="error" items="${errors}">
				
					<li>
					
						<c:out value="${error}"/>
					</li>
				</c:forEach>
			
			</ul>
	</div>
</c:if>





<c:choose>
	<c:when test="${not empty errors}">
			<c:set var="displayId" value="${formId}"/>
			<c:set var="displayRollNumber" value="${formRollNumber}"/>
			<c:set var="displayName" value="${formName}"/>
			<c:set var="displayEmail" value="${formEmail}"/>
			<c:set var="displayCourse" value="${formCourse}"/>
			<c:set var="displayAge" value="${fromAge}"/>
	</c:when>
	
	<c:otherwise>
			<c:set var="displayId" value="${student.id}"/>
			<c:set var="displayRollNumber" value="${student.rollNumber}"/>
			<c:set var="displayName" value="${student.name}"/>
			<c:set var="displayEmail" value="${student.email}"/>
			<c:set var="displayCourse" value="${student.course}"/>
			<c:set var="displayAge" value="${student.age}"/>
	</c:otherwise>
</c:choose>




















<form action="${pageContext.request.contextPath}/edit-student" method="post">



<input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">


<input type="hidden" name="id" value="${displayId}">

RollNumber:
<input type="text" name="rollNumber" value="${fn:escapeXml(displayRollNumber)}" maxlength="20">

<br><br>

Name:
<input type="text" name="name" value="${fn:escapeXml(displayName)}" maxlength="100">

<br><br>


Email: 
<input type="text" name="email" value="${fn:escapeXml(displayEmail)}" maxlength="254">

<br><br>


Course:
<input type="text" name="course" value="${fn:escapeXml(displayCourse)}" maxlength="100">

<br><br>


Age:
<input type="number" name="age" value="${fn:escapeXml(student.age)}">

<br><br>


<button type="submit">
	Update Student
</button>





</form>





</body>
</html>