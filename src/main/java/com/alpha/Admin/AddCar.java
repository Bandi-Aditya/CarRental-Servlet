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

@WebServlet("/AddCar")
public class AddCar extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        try {
            String brand = req.getParameter("brand");
            String model = req.getParameter("model");
            String yearStr = req.getParameter("year");
            String registration = req.getParameter("registrationNumber");
            String carType = req.getParameter("carType");
            String fuelType = req.getParameter("fuelType");
            String transmission = req.getParameter("transmission");
            String seatsStr = req.getParameter("seats");
            String priceStr = req.getParameter("price");
            String availability = req.getParameter("availability");
            String description = req.getParameter("description");
            String imageUrl = req.getParameter("imageUrl");

            int year = (yearStr != null && !yearStr.trim().isEmpty()) ? Integer.parseInt(yearStr.trim()) : 2025;
            int seats = (seatsStr != null && !seatsStr.trim().isEmpty()) ? Integer.parseInt(seatsStr.trim()) : 5;
            double price = (priceStr != null && !priceStr.trim().isEmpty()) ? Double.parseDouble(priceStr.trim()) : 2000.0;

            if (availability == null || availability.trim().isEmpty()) {
                availability = "Available";
            }
            if (imageUrl == null || imageUrl.trim().isEmpty()) {
                imageUrl = "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?w=800&auto=format&fit=crop&q=60";
            }

            Car carObj = new Car(brand, model, year, registration, carType, fuelType, transmission, seats, price, availability, description, imageUrl);

            EntityManager em = EMUtil.getEntityManager();
            EntityTransaction et = em.getTransaction();

            et.begin();
            em.persist(carObj);
            et.commit();
            em.close();

            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Car Added</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background: #f5f7fa; display: flex; align-items: center; justify-content: center; height: 100vh; margin: 0; }");
            out.println(".card { background: #fff; padding: 40px; border-radius: 12px; box-shadow: 0 10px 25px rgba(0,0,0,0.08); text-align: center; max-width: 400px; }");
            out.println(".icon { font-size: 50px; color: #10b981; margin-bottom: 15px; }");
            out.println("h2 { color: #111827; margin-bottom: 10px; }");
            out.println("p { color: #6b7280; font-size: 14px; margin-bottom: 25px; }");
            out.println(".btn { display: inline-block; padding: 11px 22px; background: #2563eb; color: #fff; text-decoration: none; border-radius: 7px; font-weight: 600; margin: 5px; }");
            out.println(".btn-sec { background: #4b5563; }");
            out.println("</style></head><body>");
            out.println("<div class='card'>");
            out.println("<div class='icon'>✓</div>");
            out.println("<h2>Vehicle Added Successfully!</h2>");
            out.println("<p>Car " + brand + " " + model + " (" + registration + ") is now part of the rental fleet.</p>");
            out.println("<a href='addCar.html' class='btn btn-sec'>+ Add Another Car</a>");
            out.println("<a href='manageCars.html' class='btn'>View All Cars</a>");
            out.println("</div></body></html>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<!DOCTYPE html><html><head><title>Error</title></head><body>");
            out.println("<h3 style='color:red;'>Error adding car: " + e.getMessage() + "</h3>");
            out.println("<a href='addCar.html'>Back to Form</a>");
            out.println("</body></html>");
        }
    }
}
