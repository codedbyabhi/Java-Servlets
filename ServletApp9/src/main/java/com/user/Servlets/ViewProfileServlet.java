package com.user.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view")
public class ViewProfileServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		Cookie arr[] = req.getCookies();

		String fname = null;
		if (arr.length == 0) {

			req.setAttribute("msg", "User Session Expired!!!");
			req.getRequestDispatcher("Register.jsp").forward(req, resp);
		} 
		else {
			
			for(Cookie c : arr) {
				
				if("userCookie".equals(c.getName())) {
					fname=c.getValue();
				}
			}
			req.setAttribute("fname", fname);
			req.getRequestDispatcher("ViewProfile.jsp").forward(req, resp);
		}
	}

}
