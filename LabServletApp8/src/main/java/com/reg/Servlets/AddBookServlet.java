package com.reg.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.reg.Bean.AddBookBean;
import com.reg.DAO.AddBookDAO;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		AddBookBean abb = new AddBookBean();
		
		abb.setBookName(req.getParameter("bName"));
		abb.setAuthor(req.getParameter("author"));
		abb.setPrice(req.getParameter("price"));
		
		int rowCount = new AddBookDAO().addBook(abb);
		
		if(rowCount==0) {
			req.setAttribute("bookfail", "Book NOT Inserted");
			req.getRequestDispatcher("bookFail.jsp").forward(req, resp);
		}
		else {
			req.setAttribute("bookpass", "Book Inserted Successfully");
			req.getRequestDispatcher("bookPass.jsp").forward(req, resp);
		}
	}

}
