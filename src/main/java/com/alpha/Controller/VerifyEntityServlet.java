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
import com.alpha.Admin.Car;
import com.alpha.Admin.CarManager;
import com.alpha.Customer.Customer;
import com.alpha.util.EMUtil;

@WebServlet("/VerifyEntity")
public class VerifyEntityServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String target = req.getParameter("target"); // "customer", "car", "manager"
        String id = req.getParameter("id");
        String status = req.getParameter("status");

        if (target == null || id == null || status == null) {
            out.print("{\"status\":\"error\", \"message\":\"Missing parameters\"}");
            return;
        }

        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            if ("customer".equalsIgnoreCase(target)) {
                Customer cust = em.find(Customer.class, id.trim());
                if (cust != null) {
                    cust.setVerificationStatus(status.trim());
                    em.merge(cust);
                }
            } else if ("car".equalsIgnoreCase(target)) {
                Car car = em.find(Car.class, id.trim());
                if (car != null) {
                    car.setVerificationStatus(status.trim());
                    em.merge(car);
                }
            } else if ("manager".equalsIgnoreCase(target)) {
                CarManager mgr = em.find(CarManager.class, id.trim());
                if (mgr != null) {
                    mgr.setStatus(status.trim());
                    em.merge(mgr);
                }
            }
            et.commit();
            out.print("{\"status\":\"success\", \"message\":\"Status updated to " + status + "\"}");
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
            out.print("{\"status\":\"error\", \"message\":\"" + e.getMessage() + "\"}");
        } finally {
            em.close();
        }
    }
}
