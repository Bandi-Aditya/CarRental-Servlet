package com.alpha.Customer;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/GetCustomerSession")
public class GetCustomerSessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("customerEmail") != null) {
            String email = (String) session.getAttribute("customerEmail");
            String name = (String) session.getAttribute("customerName");
            out.print("{\"isLoggedIn\": true, \"email\": \"" + escapeJson(email) + "\", \"name\": \"" + escapeJson(name) + "\"}");
        } else {
            out.print("{\"isLoggedIn\": false}");
        }
    }

    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
