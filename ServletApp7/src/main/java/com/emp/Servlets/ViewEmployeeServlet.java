package com.emp.Servlets;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.Bean.EmpBean;
import com.emp.DAO.ViewEmpDAO;

@WebServlet("/view")
public class ViewEmployeeServlet extends HttpServlet{
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		
		ArrayList<EmpBean> al = new ViewEmpDAO().reteriveData();
		req.setAttribute("list", al);
		req.getRequestDispatcher("ViewEmployee.jsp").forward(req, res);
		
	}

}
