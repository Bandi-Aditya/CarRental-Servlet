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
import com.alpha.Admin.Car;
import com.alpha.util.EMUtil;

@WebServlet("/CancelBooking")
public class CancelBookingServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("customerEmail") == null) {
            out.print("{\"status\":\"error\", \"message\":\"Unauthorized session.\"}");
            return;
        }

        String customerEmail = (String) session.getAttribute("customerEmail");
        String bookingIdStr = req.getParameter("bookingId");

        if (bookingIdStr == null || bookingIdStr.trim().isEmpty()) {
            out.print("{\"status\":\"error\", \"message\":\"Booking ID is required.\"}");
            return;
        }

        Long bookingId = Long.parseLong(bookingIdStr.trim());

        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            Booking booking = em.find(Booking.class, bookingId);
            if (booking == null) {
                et.rollback();
                out.print("{\"status\":\"error\", \"message\":\"Booking not found.\"}");
                return;
            }

            if (!customerEmail.equalsIgnoreCase(booking.getCustomerEmail())) {
                et.rollback();
                out.print("{\"status\":\"error\", \"message\":\"You can only cancel your own bookings.\"}");
                return;
            }

            if ("CANCELLED".equalsIgnoreCase(booking.getStatus())) {
                et.rollback();
                out.print("{\"status\":\"error\", \"message\":\"Booking is already cancelled.\"}");
                return;
            }

            booking.setStatus("CANCELLED");
            em.merge(booking);

            // Re-enable car availability
            Car car = em.find(Car.class, booking.getCarRegistration());
            if (car != null) {
                car.setAvailability("Available");
                em.merge(car);
            }

            et.commit();
            out.print("{\"status\":\"success\", \"message\":\"Booking cancelled successfully.\"}");

        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
            out.print("{\"status\":\"error\", \"message\":\"" + e.getMessage() + "\"}");
        } finally {
            em.close();
        }
    }
}
