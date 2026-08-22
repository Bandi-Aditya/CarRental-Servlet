package com.alpha.Admin;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "cars")
public class Car {
    @Id
    private String registration;
    
    private String car; // Brand name
    private String caModel; // Model name
    private int year;
    private String carType;
    private String fuelType;
    private String transmission;
    private int seats;
    private double price;
    private String availability = "Available"; // "Available", "Booked", "Unavailable"
    
    private String verificationStatus = "CERTIFIED"; // "CERTIFIED", "PENDING", "SUSPENDED"
    private String addedBy = "Fleet Manager";
    
    @Column(length = 1000)
    private String description;
    private String imageUrl;

    public Car() {
        super();
    }

    public Car(String car, String caModel, int year, String registration, String carType, 
               String fuelType, String transmission, int seats, double price, 
               String availability, String description, String imageUrl) {
        super();
        this.car = car;
        this.caModel = caModel;
        this.year = year;
        this.registration = registration;
        this.carType = carType;
        this.fuelType = fuelType;
        this.transmission = transmission;
        this.seats = seats;
        this.price = price;
        this.availability = (availability != null && !availability.isEmpty()) ? availability : "Available";
        this.verificationStatus = "CERTIFIED";
        this.addedBy = "Fleet Manager";
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public Car(String car, String caModel, String registration) {
        super();
        this.car = car;
        this.caModel = caModel;
        this.registration = registration;
        this.availability = "Available";
        this.verificationStatus = "CERTIFIED";
        this.addedBy = "Fleet Manager";
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public String getCar() {
        return car;
    }

    public void setCar(String car) {
        this.car = car;
    }

    public String getCaModel() {
        return caModel;
    }

    public void setCaModel(String caModel) {
        this.caModel = caModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getCarType() {
        return carType;
    }

    public void setCarType(String carType) {
        this.carType = carType;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getTransmission() {
        return transmission;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public String getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(String addedBy) {
        this.addedBy = addedBy;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
