package com.alpha.Admin;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AdminLogin")
public class AdminLogin extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String actualUser="Aditya";
		String actualPass="123";
		String User=req.getParameter("username");
		String Pass=req.getParameter("password");
		if(actualUser.equals(User) && actualPass.equals(Pass)) {
			HttpSession session=req.getSession(true);
			req.getRequestDispatcher("Adminhome.html").forward(req, resp);
		}else {
			//res.getWriter().print("The Details you entered are Wrong");
			System.out.println("Wrong Details");
		}
	}
}
