package com.sro.BookMyRide.dto;

public class DriverStatusRequest {
    private String email;
    private String status; // AVAILABLE / OFFLINE

    public DriverStatusRequest() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
