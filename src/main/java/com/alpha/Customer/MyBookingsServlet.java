package com.alpha.Customer;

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
import javax.servlet.http.HttpSession;
import com.alpha.util.EMUtil;

@WebServlet("/MyBookings")
public class MyBookingsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("customerEmail") == null) {
            out.print("[]");
            return;
        }

        String customerEmail = (String) session.getAttribute("customerEmail");

        EntityManager em = EMUtil.getEntityManager();
        try {
            TypedQuery<Booking> query = em.createQuery(
                "SELECT b FROM Booking b WHERE b.customerEmail = :email ORDER BY b.bookingId DESC", Booking.class);
            query.setParameter("email", customerEmail);
            List<Booking> bookings = query.getResultList();

            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < bookings.size(); i++) {
                Booking b = bookings.get(i);
                json.append("{")
                    .append("\"bookingId\":").append(b.getBookingId()).append(",")
                    .append("\"customerEmail\":\"").append(escapeJson(b.getCustomerEmail())).append("\",")
                    .append("\"customerName\":\"").append(escapeJson(b.getCustomerName())).append("\",")
                    .append("\"carRegistration\":\"").append(escapeJson(b.getCarRegistration())).append("\",")
                    .append("\"carBrandModel\":\"").append(escapeJson(b.getCarBrandModel())).append("\",")
                    .append("\"startDate\":\"").append(escapeJson(b.getStartDate())).append("\",")
                    .append("\"endDate\":\"").append(escapeJson(b.getEndDate())).append("\",")
                    .append("\"totalDays\":").append(b.getTotalDays()).append(",")
                    .append("\"totalAmount\":").append(b.getTotalAmount()).append(",")
                    .append("\"status\":\"").append(escapeJson(b.getStatus())).append("\",")
                    .append("\"bookingDate\":\"").append(escapeJson(b.getBookingDate())).append("\"")
                    .append("}");
                if (i < bookings.size() - 1) {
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
