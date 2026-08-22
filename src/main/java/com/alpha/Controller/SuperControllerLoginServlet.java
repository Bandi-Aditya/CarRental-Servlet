package com.alpha.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SuperControllerLogin")
public class SuperControllerLoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processLogin(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processLogin(req, resp);
    }

    private void processLogin(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("controller".equalsIgnoreCase(user) && "super123".equals(pass)) {
            HttpSession session = req.getSession(true);
            session.setAttribute("superController", true);
            resp.sendRedirect("SuperControllerHome.html");
        } else {
            out.println("<!DOCTYPE html><html><head><title>Access Denied</title><style>body{font-family:Arial;text-align:center;padding:50px;}</style></head><body>");
            out.println("<h2 style='color:#ef4444;'>Invalid Super Controller Credentials</h2>");
            out.println("<p>Default Login: Username: <b>controller</b> | Password: <b>super123</b></p>");
            out.println("<a href='SuperControllerLogin.html' style='display:inline-block;padding:10px 20px;background:#2563eb;color:#fff;text-decoration:none;border-radius:6px;'>Try Again</a>");
            out.println("</body></html>");
        }
    }
}
