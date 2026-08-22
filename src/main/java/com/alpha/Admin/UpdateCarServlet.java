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

@WebServlet("/UpdateCar")
public class UpdateCarServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String registration = req.getParameter("registration");
        String brand = req.getParameter("brand");
        String model = req.getParameter("model");
        String yearStr = req.getParameter("year");
        String priceStr = req.getParameter("price");
        String availability = req.getParameter("availability");

        if (registration == null || registration.trim().isEmpty()) {
            out.print("{\"status\":\"error\", \"message\":\"Registration number is required\"}");
            return;
        }

        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            Car car = em.find(Car.class, registration.trim());
            if (car != null) {
                if (brand != null && !brand.trim().isEmpty()) car.setCar(brand.trim());
                if (model != null && !model.trim().isEmpty()) car.setCaModel(model.trim());
                if (yearStr != null && !yearStr.trim().isEmpty()) car.setYear(Integer.parseInt(yearStr.trim()));
                if (priceStr != null && !priceStr.trim().isEmpty()) car.setPrice(Double.parseDouble(priceStr.trim()));
                if (availability != null && !availability.trim().isEmpty()) car.setAvailability(availability.trim());

                em.merge(car);
                et.commit();
                out.print("{\"status\":\"success\", \"message\":\"Car updated successfully\"}");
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
