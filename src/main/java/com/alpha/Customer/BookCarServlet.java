package com.alpha.Customer;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.alpha.Admin.Car;
import com.alpha.util.EMUtil;

@WebServlet("/BookCar")
public class BookCarServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("customerEmail") == null) {
            out.print("{\"status\":\"error\", \"message\":\"Please log in as a customer to book a car.\"}");
            return;
        }

        String customerEmail = (String) session.getAttribute("customerEmail");
        String customerName = (String) session.getAttribute("customerName");
        if (customerName == null) customerName = "Valued Customer";

        String registration = req.getParameter("registration");
        String startDate = req.getParameter("startDate");
        String endDate = req.getParameter("endDate");
        String totalDaysStr = req.getParameter("totalDays");
        String totalAmountStr = req.getParameter("totalAmount");

        if (registration == null || startDate == null || endDate == null || registration.trim().isEmpty()) {
            out.print("{\"status\":\"error\", \"message\":\"Missing booking parameters.\"}");
            return;
        }

        int totalDays = (totalDaysStr != null && !totalDaysStr.trim().isEmpty()) ? Integer.parseInt(totalDaysStr.trim()) : 1;
        double totalAmount = (totalAmountStr != null && !totalAmountStr.trim().isEmpty()) ? Double.parseDouble(totalAmountStr.trim()) : 0.0;

        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            Car car = em.find(Car.class, registration.trim());
            if (car == null) {
                et.rollback();
                out.print("{\"status\":\"error\", \"message\":\"Selected car not found.\"}");
                return;
            }

            if (!"Available".equalsIgnoreCase(car.getAvailability())) {
                et.rollback();
                out.print("{\"status\":\"error\", \"message\":\"Car is currently unavailable or already booked.\"}");
                return;
            }

            // Update car status to Booked
            car.setAvailability("Booked");
            em.merge(car);

            String brandModel = car.getCar() + " " + car.getCaModel();
            String bookingDate = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());

            Booking booking = new Booking(customerEmail, customerName, car.getRegistration(),
                                          brandModel, startDate, endDate, totalDays, totalAmount, bookingDate);
            em.persist(booking);

            et.commit();

            out.print("{\"status\":\"success\", \"message\":\"Booking confirmed successfully!\", \"bookingId\":" + booking.getBookingId() + "}");

        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
            out.print("{\"status\":\"error\", \"message\":\"" + e.getMessage() + "\"}");
        } finally {
            em.close();
        }
    }
}
