package com.alpha.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.persistence.EntityManager;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.alpha.Admin.Car;
import com.alpha.Admin.CarManager;
import com.alpha.Customer.Booking;
import com.alpha.Customer.Customer;
import com.alpha.util.EMUtil;

@WebServlet("/SuperControllerData")
public class SuperControllerDataServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        EntityManager em = EMUtil.getEntityManager();
        try {
            List<CarManager> managers = em.createQuery("SELECT m FROM CarManager m", CarManager.class).getResultList();
            List<Customer> customers = em.createQuery("SELECT c FROM Customer c", Customer.class).getResultList();
            List<Car> cars = em.createQuery("SELECT c FROM Car c", Car.class).getResultList();
            List<Booking> bookings = em.createQuery("SELECT b FROM Booking b ORDER BY b.bookingId DESC", Booking.class).getResultList();

            StringBuilder json = new StringBuilder("{");

            // Managers JSON
            json.append("\"managers\":[");
            for (int i = 0; i < managers.size(); i++) {
                CarManager m = managers.get(i);
                json.append("{")
                    .append("\"username\":\"").append(escape(m.getUsername())).append("\",")
                    .append("\"name\":\"").append(escape(m.getName())).append("\",")
                    .append("\"email\":\"").append(escape(m.getEmail())).append("\",")
                    .append("\"status\":\"").append(escape(m.getStatus())).append("\"")
                    .append("}");
                if (i < managers.size() - 1) json.append(",");
            }
            json.append("],");

            // Customers JSON
            json.append("\"customers\":[");
            for (int i = 0; i < customers.size(); i++) {
                Customer c = customers.get(i);
                json.append("{")
                    .append("\"email\":\"").append(escape(c.getEmail())).append("\",")
                    .append("\"name\":\"").append(escape(c.getName())).append("\",")
                    .append("\"phone\":\"").append(escape(c.getPhone())).append("\",")
                    .append("\"licenseNumber\":\"").append(escape(c.getLicenseNumber())).append("\",")
                    .append("\"verificationStatus\":\"").append(escape(c.getVerificationStatus() != null ? c.getVerificationStatus() : "VERIFIED")).append("\"")
                    .append("}");
                if (i < customers.size() - 1) json.append(",");
            }
            json.append("],");

            // Cars JSON
            json.append("\"cars\":[");
            for (int i = 0; i < cars.size(); i++) {
                Car c = cars.get(i);
                json.append("{")
                    .append("\"registration\":\"").append(escape(c.getRegistration())).append("\",")
                    .append("\"car\":\"").append(escape(c.getCar())).append("\",")
                    .append("\"caModel\":\"").append(escape(c.getCaModel())).append("\",")
                    .append("\"year\":").append(c.getYear()).append(",")
                    .append("\"price\":").append(c.getPrice()).append(",")
                    .append("\"availability\":\"").append(escape(c.getAvailability())).append("\",")
                    .append("\"verificationStatus\":\"").append(escape(c.getVerificationStatus() != null ? c.getVerificationStatus() : "CERTIFIED")).append("\",")
                    .append("\"addedBy\":\"").append(escape(c.getAddedBy() != null ? c.getAddedBy() : "Fleet Manager")).append("\"")
                    .append("}");
                if (i < cars.size() - 1) json.append(",");
            }
            json.append("],");

            // Bookings JSON
            json.append("\"bookings\":[");
            for (int i = 0; i < bookings.size(); i++) {
                Booking b = bookings.get(i);
                json.append("{")
                    .append("\"bookingId\":").append(b.getBookingId()).append(",")
                    .append("\"customerEmail\":\"").append(escape(b.getCustomerEmail())).append("\",")
                    .append("\"customerName\":\"").append(escape(b.getCustomerName())).append("\",")
                    .append("\"carBrandModel\":\"").append(escape(b.getCarBrandModel())).append("\",")
                    .append("\"carRegistration\":\"").append(escape(b.getCarRegistration())).append("\",")
                    .append("\"startDate\":\"").append(escape(b.getStartDate())).append("\",")
                    .append("\"endDate\":\"").append(escape(b.getEndDate())).append("\",")
                    .append("\"totalAmount\":").append(b.getTotalAmount()).append(",")
                    .append("\"status\":\"").append(escape(b.getStatus())).append("\"")
                    .append("}");
                if (i < bookings.size() - 1) json.append(",");
            }
            json.append("]");

            json.append("}");
            out.print(json.toString());

        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"error\":\"" + e.getMessage() + "\"}");
        } finally {
            em.close();
        }
    }

    private String escape(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }
}
