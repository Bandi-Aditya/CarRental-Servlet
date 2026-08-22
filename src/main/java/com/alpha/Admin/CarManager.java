package com.alpha.Admin;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "car_managers")
public class CarManager {
    @Id
    private String username;
    private String name;
    private String email;
    private String password;
    private String status = "ACTIVE"; // "ACTIVE", "SUSPENDED"

    public CarManager() {
        super();
    }

    public CarManager(String username, String name, String email, String password, String status) {
        super();
        this.username = username;
        this.name = name;
        this.email = email;
        this.password = password;
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
