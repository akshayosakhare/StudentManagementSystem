<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>
</head>
<body>

<h2>Add Student</h2>



<c:if test="${not empty errors}">

    <div style="color:red;">

        <strong>Please correct the following errors:</strong>

        <ul>
            <c:forEach var="error" items="${errors}">
                <li><c:out value="${error}"/></li>
            </c:forEach>
        </ul>

    </div>

</c:if>


<form action="${pageContext.request.contextPath}/add-student" method="post">



<input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">



<label>Roll Number: </label>
<input type="text" name="rollNumber" value="${fn:escapeXml(formRollNumber)}" maxlength="20">


<br><br>

<label>Name: </label>
<input type="text" name="name" value="${fn:escapeXml(formName)}" maxlength="100">


<br><br>


<label>Email: </label>
<input type="text" name="email" value="${fn:escapeXml(formEmail)}" maxlength="254">


<br><br>


<label>Course: </label>
<input type="text" name="course" value="${fn:escapeXml(formCourse)}" maxlength="100">

<br><br>

<label>Age: </label>
<input type="text" name="age" value="${fn:escapeXml(formAge)}">

<br><br>

<button type="submit">
	Add Student
</button>











</form>

</body>
</html>