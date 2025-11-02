package com.sro.BookMyRide.model;

public class Register {
    private String name;
    private String email;
    private String password;
    private String role;
    private String phone;

    private String vehicle_number;
    private String status;
    private Double lat;
    private Double lng;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getVehicle_number() { return vehicle_number; }
    public void setVehicle_number(String vehicle_number) { this.vehicle_number = vehicle_number; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }

    public Double getLng() { return lng; }
    public void setLng(Double lng) { this.lng = lng; }
}
