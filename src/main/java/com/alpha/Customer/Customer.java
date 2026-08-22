package com.alpha.Customer;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    private String email;
    private String name;
    private String phone;
    private String password;
    private String licenseNumber;
    private String verificationStatus = "VERIFIED"; // "VERIFIED", "PENDING", "REJECTED"

    public Customer() {
        super();
    }

    public Customer(String email, String name, String phone, String password, String licenseNumber) {
        super();
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.password = password;
        this.licenseNumber = licenseNumber;
        this.verificationStatus = "VERIFIED";
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }
}
