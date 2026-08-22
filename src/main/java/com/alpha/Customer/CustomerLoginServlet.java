package com.alpha.Customer;

import java.io.IOException;
import java.io.PrintWriter;
import javax.persistence.EntityManager;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.alpha.util.EMUtil;

@WebServlet("/CustomerLogin")
public class CustomerLoginServlet extends HttpServlet {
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

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            resp.sendRedirect("CustomerLogin.html?error=1");
            return;
        }

        EntityManager em = EMUtil.getEntityManager();
        try {
            Customer cust = em.find(Customer.class, email.trim().toLowerCase());
            if (cust != null && password.equals(cust.getPassword())) {
                HttpSession session = req.getSession(true);
                session.setAttribute("customerEmail", cust.getEmail());
                session.setAttribute("customerName", cust.getName());
                resp.sendRedirect("Customerhome.html");
            } else {
                out.println("<!DOCTYPE html><html><head><title>Login Failed</title><style>body{font-family:Arial;text-align:center;padding:50px;}</style></head><body>");
                out.println("<h2 style='color:#ef4444;'>Invalid Email or Password</h2>");
                out.println("<p>Please check your credentials and try again.</p>");
                out.println("<a href='CustomerLogin.html' style='display:inline-block;padding:10px 20px;background:#2563eb;color:#fff;text-decoration:none;border-radius:6px;'>Back to Login</a>");
                out.println("</body></html>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3 style='color:red;'>Login error: " + e.getMessage() + "</h3>");
        } finally {
            em.close();
        }
    }
}
