<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Server Error</title>
</head>
<body>

<h2>500 - Internal Server Error</h2>


<p> Something went wrong while processing your request. </p>

<p> Please try again later.</p>

<a href="${pageContext.request.contextPath}/dashboard">
	Back to Dashboard
</a>

</body>
</html>