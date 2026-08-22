package com.alpha.Customer;

import java.io.IOException;
import java.io.PrintWriter;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.alpha.util.EMUtil;

@WebServlet("/CustomerRegister")
public class CustomerRegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");
        String licenseNumber = req.getParameter("licenseNumber");

        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            out.println("<h3 style='color:red;'>Email and password are required!</h3>");
            return;
        }

        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            Customer existing = em.find(Customer.class, email.trim().toLowerCase());
            if (existing != null) {
                et.rollback();
                out.println("<!DOCTYPE html><html><head><title>Error</title><style>body{font-family:Arial;text-align:center;padding:50px;}</style></head><body>");
                out.println("<h2 style='color:#ef4444;'>Account Already Exists</h2>");
                out.println("<p>An account with email " + email + " is already registered.</p>");
                out.println("<a href='CustomerLogin.html' style='display:inline-block;padding:10px 20px;background:#2563eb;color:#fff;text-decoration:none;border-radius:6px;'>Go to Login</a>");
                out.println("</body></html>");
                return;
            }

            Customer cust = new Customer(email.trim().toLowerCase(), name, phone, password, licenseNumber);
            em.persist(cust);
            et.commit();

            HttpSession session = req.getSession(true);
            session.setAttribute("customerEmail", cust.getEmail());
            session.setAttribute("customerName", cust.getName());

            resp.sendRedirect("Customerhome.html");

        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
            out.println("<h3 style='color:red;'>Registration failed: " + e.getMessage() + "</h3>");
        } finally {
            em.close();
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("CustomerRegister.html");
    }
}
