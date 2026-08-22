package com.alpha.Admin;

import java.io.IOException;
import java.io.PrintWriter;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.alpha.util.EMUtil;

@WebServlet("/DeleteCar")
public class DeleteCarServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        process(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        process(req, resp);
    }

    private void process(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String reg = req.getParameter("registration");

        if (reg == null || reg.trim().isEmpty()) {
            out.print("{\"status\":\"error\", \"message\":\"Registration number is required\"}");
            return;
        }

        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            Car car = em.find(Car.class, reg.trim());
            if (car != null) {
                em.remove(car);
                et.commit();
                out.print("{\"status\":\"success\", \"message\":\"Car deleted successfully\"}");
            } else {
                et.rollback();
                out.print("{\"status\":\"error\", \"message\":\"Car not found\"}");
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
