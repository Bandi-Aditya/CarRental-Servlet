package com.alpha.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.alpha.Admin.CarManager;
import com.alpha.util.EMUtil;

@WebServlet("/ManageManager")
public class ManageManagerServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String action = req.getParameter("action"); // "add", "delete"
        String username = req.getParameter("username");
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (username == null || username.trim().isEmpty()) {
            out.print("{\"status\":\"error\", \"message\":\"Username is required\"}");
            return;
        }

        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            if ("add".equalsIgnoreCase(action)) {
                CarManager mgr = new CarManager(username.trim(), name, email, password, "ACTIVE");
                em.persist(mgr);
                et.commit();
                out.print("{\"status\":\"success\", \"message\":\"Car Manager created successfully\"}");
            } else if ("delete".equalsIgnoreCase(action)) {
                CarManager mgr = em.find(CarManager.class, username.trim());
                if (mgr != null) {
                    em.remove(mgr);
                    et.commit();
                    out.print("{\"status\":\"success\", \"message\":\"Manager removed\"}");
                } else {
                    et.rollback();
                    out.print("{\"status\":\"error\", \"message\":\"Manager not found\"}");
                }
            } else {
                et.rollback();
                out.print("{\"status\":\"error\", \"message\":\"Invalid action\"}");
            }
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
            out.print("{\"status\":\"error\", \"message\":\"" + e.getMessage() + "\"}");
        } finally {
            em.close();
        }
    }
}
