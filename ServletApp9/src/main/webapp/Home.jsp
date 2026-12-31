<%@page import="com.user.Bean.UserBean"%>
<%@ page %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
	<h1>
	<%
	 UserBean ub = (UserBean)application.getAttribute("userBean");
	 out.println("Welcome : "+ub.getFirstName()+"!!!<br><br>");
	%>
	<a href="view">View Profile</a><br><br>
	<a href="logout">Logout</a>
	</h1>

</body>
</html>