<%@page import="com.user.Bean.UserBean"%>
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
			String user = (String) request.getAttribute("fname");
			UserBean ub = (UserBean) application.getAttribute("userBean");
			
			out.println("This Session belongs to : "+user+"<br><br>");
			%>
			<form action="update" method="post">
			<label>FirstName : </label>
			<input type="text" name="ufname" value="<%=ub.getFirstName() %>"><br><br>
			
			<label>LastName : </label>
			<input type="text" name="ulname" value="<%=ub.getLastName() %>"><br><br>
			
			<label>Mail-Id : </label>
			<input type="text" name="umail" value="<%=ub.getMailId() %>"><br><br>
			
			<label>Phone : </label>
			<input type="text" name="uphone" value="<%=ub.getPhone() %>"><br><br>
			
			<input type="submit" value="Update"> 
			</form>
		</h1>
</body>
</html>