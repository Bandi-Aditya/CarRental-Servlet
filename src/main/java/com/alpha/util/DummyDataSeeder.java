package com.alpha.util;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import com.alpha.Admin.Car;
import com.alpha.Admin.CarManager;

public class DummyDataSeeder {

    public static synchronized void seedIfEmpty() {
        EntityManager em = EMUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            TypedQuery<Long> carCountQuery = em.createQuery("SELECT COUNT(c) FROM Car c", Long.class);
            Long carCount = carCountQuery.getSingleResult();

            if (carCount == 0) {
                et.begin();

                Car c1 = new Car("Toyota", "Fortuner", 2025, "TS09AB1234", "SUV", "Diesel", "Automatic", 7, 3500.0, 
                                 "Available", "Premium 7-seater SUV perfect for family road trips and rugged terrains.", 
                                 "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?w=800&auto=format&fit=crop&q=60");

                Car c2 = new Car("Honda", "City", 2024, "KA01CD5678", "Sedan", "Petrol", "Automatic", 5, 2200.0, 
                                 "Available", "Sleek executive sedan offering superior mileage, plush interiors, and smooth driving.", 
                                 "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?w=800&auto=format&fit=crop&q=60");

                Car c3 = new Car("Hyundai", "i20 N Line", 2024, "MH02EF9012", "Hatchback", "Petrol", "Manual", 5, 1500.0, 
                                 "Available", "Sporty premium hatchback designed for swift city commuting and effortless parking.", 
                                 "https://images.unsplash.com/photo-1541899481282-d53bffe3c35d?w=800&auto=format&fit=crop&q=60");

                Car c4 = new Car("BMW", "5 Series", 2025, "DL03GH3456", "Luxury", "Hybrid", "Automatic", 5, 7500.0, 
                                 "Available", "Ultimate luxury sedan with massage seats, ambient lighting, and top-tier safety.", 
                                 "https://images.unsplash.com/photo-1555215695-3004980ad54e?w=800&auto=format&fit=crop&q=60");

                Car c5 = new Car("Mahindra", "Thar 4x4", 2024, "HR26JK7890", "MUV", "Diesel", "Manual", 4, 2800.0, 
                                 "Available", "Iconic 4x4 off-roader with convertible top for ultimate adventure enthusiasts.", 
                                 "https://images.unsplash.com/photo-1503376780353-7e6692767b70?w=800&auto=format&fit=crop&q=60");

                Car c6 = new Car("Tesla", "Model 3", 2025, "AP09LM1122", "Luxury", "Electric", "Automatic", 5, 5000.0, 
                                 "Available", "100% Electric luxury vehicle with autopilot features and instant torque response.", 
                                 "https://images.unsplash.com/photo-1560958089-b8a1929cea89?w=800&auto=format&fit=crop&q=60");

                em.persist(c1);
                em.persist(c2);
                em.persist(c3);
                em.persist(c4);
                em.persist(c5);
                em.persist(c6);

                et.commit();
                System.out.println("Dummy cars seeded successfully into database.");
            }

            // Seed default manager if missing
            TypedQuery<Long> mgrCountQuery = em.createQuery("SELECT COUNT(m) FROM CarManager m", Long.class);
            Long mgrCount = mgrCountQuery.getSingleResult();
            if (mgrCount == 0) {
                et.begin();
                CarManager mgr = new CarManager("Aditya", "Aditya (Fleet Manager)", "aditya@driveeasy.com", "123", "ACTIVE");
                em.persist(mgr);
                et.commit();
            }

        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
