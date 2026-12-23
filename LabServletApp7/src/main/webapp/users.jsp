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
<%
	
	String name = (String)request.getAttribute("name");
	String email =(String)request.getAttribute("email");
	String password = (String)request.getAttribute("pwd");
	
	
	out.println("<h1>User Register Successfully</h1>");
	
	out.println("<p>Welcome,"+name+"<p>");
	out.println("<a href='index.html'><button type='button'>Go to Home</button><a>");	
	
%>
</center>
</body>
</html>