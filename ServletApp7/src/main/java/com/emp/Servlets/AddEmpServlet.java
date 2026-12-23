package com.emp.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.Bean.EmpBean;
import com.emp.DAO.AddEmpDAO;

@WebServlet("/aes")
public class AddEmpServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		
		EmpBean bean = new EmpBean();
		
		bean.setEmpId(req.getParameter("id"));
		bean.setEmpFName(req.getParameter("fname"));
		bean.setEmpLName(req.getParameter("lname"));
		bean.setEmpSal(Integer.parseInt(req.getParameter("salary")));
		bean.setEmpAdd(req.getParameter("address"));
		
		
		int rowCount = new AddEmpDAO().insertData(bean);
		
		if(rowCount==0) {
			
			throw new RuntimeException("Data NOT inserted!!!");
		}
		else {
			req.setAttribute("msg","Employee Record Inserted");
			req.getRequestDispatcher("display.jsp").forward(req, res);
		}	
	
	}

}
