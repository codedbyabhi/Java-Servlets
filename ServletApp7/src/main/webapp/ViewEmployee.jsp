<%@page import="java.util.Iterator" %>
<%@page import="com.emp.Bean.EmpBean" %>
<%@page import="java.util.ArrayList" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Data</title>
</head>
<body>
	<center>
		<h1>
			<%
			ArrayList<EmpBean> al = (ArrayList<EmpBean>)request.getAttribute("list");
			if(al.size()==0){
				out.println("Employee Data Not found");
			}
			else{
				Iterator<EmpBean> i = al.iterator();
				while(i.hasNext()){
					EmpBean eb = i.next();
					out.println(eb.getEmpId()+" "+eb.getEmpFName()+" "+eb.getEmpLName()+" "+eb.getEmpSal()+" "+eb.getEmpAdd()+"<br><br>");
				}
			}
			%>
		</h1>
		<br>
		<a href="index.html">Back to HOME</a>
</body>
</html>
