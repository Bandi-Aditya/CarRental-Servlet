package com.alpha.Admin;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.alpha.util.DummyDataSeeder;
import com.alpha.util.EMUtil;

@WebServlet("/GetCars")
public class GetCarsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // Seed dummy data if DB is empty
        DummyDataSeeder.seedIfEmpty();

        EntityManager em = EMUtil.getEntityManager();
        try {
            TypedQuery<Car> query = em.createQuery("SELECT c FROM Car c", Car.class);
            List<Car> cars = query.getResultList();

            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < cars.size(); i++) {
                Car c = cars.get(i);
                json.append("{")
                    .append("\"registration\":\"").append(escapeJson(c.getRegistration())).append("\",")
                    .append("\"car\":\"").append(escapeJson(c.getCar())).append("\",")
                    .append("\"caModel\":\"").append(escapeJson(c.getCaModel())).append("\",")
                    .append("\"year\":").append(c.getYear()).append(",")
                    .append("\"carType\":\"").append(escapeJson(c.getCarType())).append("\",")
                    .append("\"fuelType\":\"").append(escapeJson(c.getFuelType())).append("\",")
                    .append("\"transmission\":\"").append(escapeJson(c.getTransmission())).append("\",")
                    .append("\"seats\":").append(c.getSeats()).append(",")
                    .append("\"price\":").append(c.getPrice()).append(",")
                    .append("\"availability\":\"").append(escapeJson(c.getAvailability())).append("\",")
                    .append("\"verificationStatus\":\"").append(escapeJson(c.getVerificationStatus() != null ? c.getVerificationStatus() : "CERTIFIED")).append("\",")
                    .append("\"addedBy\":\"").append(escapeJson(c.getAddedBy() != null ? c.getAddedBy() : "Fleet Manager")).append("\",")
                    .append("\"description\":\"").append(escapeJson(c.getDescription())).append("\",")
                    .append("\"imageUrl\":\"").append(escapeJson(c.getImageUrl())).append("\"")
                    .append("}");
                if (i < cars.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");

            out.print(json.toString());
        } catch (Exception e) {
            e.printStackTrace();
            out.print("[]");
        } finally {
            em.close();
        }
    }

    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\b", "\\b")
                  .replace("\f", "\\f")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
