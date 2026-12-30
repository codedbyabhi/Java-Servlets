package com.reg.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.reg.Bean.BookBean;
import com.reg.DAO.AddBookDAO;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		BookBean abb = new BookBean();
		
		abb.setBookName(req.getParameter("bName"));
		abb.setAuthor(req.getParameter("author"));
		abb.setPrice(req.getParameter("price"));
		
		int rowCount = new AddBookDAO().addBook(abb);
		
		if(rowCount==0) {
			res.setContentType("text/html");
			res.getWriter().println("<p>Book NOT Inserted</p>");
			req.getRequestDispatcher("AddBook.html").include(req, res);
		}
		else {
			req.setAttribute("bookpass", "Book Inserted Successfully");
			req.getRequestDispatcher("bookPass.jsp").forward(req, res);
		}
	}

}
