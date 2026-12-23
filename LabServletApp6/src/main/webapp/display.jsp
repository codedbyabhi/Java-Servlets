<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	String name = request.getParameter("name");
	String age = request.getParameter("age");
	String mobile = request.getParameter("number");
	String email = request.getParameter("email");
	String dept = request.getParameter("dept");
	String salary = request.getParameter("sal");
	String city = request.getParameter("city");
	String desg = request.getParameter("desg");
	String exp = request.getParameter("exp");
	String join = request.getParameter("date");
	
	out.println("<center><br><br>");
	out.println("<h1>Person Details</h1><br><br>");
	out.println("<h3> Name : "+name+"</h3>");
	out.println("<h3> Age : "+age+"</h3>");
	out.println("<h3> Mobile : "+mobile+"</h3>");
	out.println("<h3> Email : "+email+"</h3>");
	out.println("<h3> Department : "+dept+"</h3>");
	out.println("<h3> Salary : "+salary+"</h3>");
	out.println("<h3> City : "+city+"</h3>");
	out.println("<h3> Designation : "+desg+"</h3>");
	out.println("<h3> Experience : "+exp+"</h3>");
	out.println("<h3> Joining Date : "+join+"</h3>");
%>
</body>
</html>