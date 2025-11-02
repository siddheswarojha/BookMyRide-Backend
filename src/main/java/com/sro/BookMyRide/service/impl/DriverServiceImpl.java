package com.sro.BookMyRide.service.impl;

import com.sro.BookMyRide.dto.DriverStatusRequest;
import com.sro.BookMyRide.model.User;
import com.sro.BookMyRide.repository.UserRepository;
import com.sro.BookMyRide.service.api.IDriverService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class DriverServiceImpl implements IDriverService {

    private final UserRepository userRepo;

    public DriverServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public Map<String, Object> getDriverStatus(String email) {

        String status = getStatus(email);

        Map<String, Object> res = new HashMap<>();
        res.put("email", email);
        res.put("status", status);

        return res;
    }

    @Override
    @Transactional
    public String updateDriverStatus(DriverStatusRequest req) {

        updateStatus(req.getEmail(), req.getStatus());

        return "Driver status updated successfully";
    }

    @Override
    @Transactional
    public void updateStatus(String email, String status) {
        User driver = userRepo.findByEmail(email)
                .filter(u -> u.getRole().equalsIgnoreCase("DRIVER"))
                .orElseThrow(() -> new RuntimeException("Driver not found: " + email));

        if ("OFFLINE".equalsIgnoreCase(status) &&
                "ON_TRIP".equalsIgnoreCase(driver.getStatus())) {
            throw new RuntimeException("Driver cannot go offline while on trip");
        }

        driver.setStatus(status.toUpperCase());
        userRepo.save(driver);
    }

    @Override
    @Transactional
    public void setAvailability(Long driverId, boolean available, Double lat, Double lng) {
        User driver = userRepo.findById(driverId)
                .filter(d -> d.getRole().equalsIgnoreCase("DRIVER"))
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setStatus(available ? "AVAILABLE" : "OFFLINE");
        if (lat != null && lng != null) {
            driver.setLat(lat);
            driver.setLng(lng);
        }
    }

    @Override
    @Transactional
    public void updateLocation(Long driverId, Double lat, Double lng) {
        User driver = userRepo.findById(driverId)
                .filter(d -> d.getRole().equalsIgnoreCase("DRIVER"))
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setLat(lat);
        driver.setLng(lng);
    }

    @Override
    public String getStatus(String email) {
        User driver = userRepo.findByEmail(email)
                .filter(d -> d.getRole().equalsIgnoreCase("DRIVER"))
                .orElseThrow(() -> new RuntimeException("Driver not found: " + email));

        return driver.getStatus();
    }
}
