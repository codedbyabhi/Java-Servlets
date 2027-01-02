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
		String data = (String) request.getAttribute("success");
		out.println(data);
	%>
	<br><a href="index.html">Go To Home</a>
	</h1>
</body>
</html>