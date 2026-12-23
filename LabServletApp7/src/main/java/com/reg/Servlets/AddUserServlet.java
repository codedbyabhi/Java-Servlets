package com.reg.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.reg.Bean.UserBean;
import com.reg.DAO.AddUserDAO;

@WebServlet("/reg")
public class AddUserServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		
		UserBean bean = new UserBean();
		
		bean.setName(req.getParameter("name"));
		bean.setEmail(req.getParameter("email"));
		bean.setPassword(req.getParameter("pwd"));
		
		int rowCount = new AddUserDAO().insertData(bean);
		
		if(rowCount==0) {
			throw new RuntimeException("Data Not Inserted");
		}
		System.out.println("Data Inserted");
		
		req.setAttribute("name", bean.getName());
		req.setAttribute("email", bean.getEmail());
		req.setAttribute("pwd", bean.getEmail());
		
		req.getRequestDispatcher("users.jsp").forward(req, res);
	}

}
