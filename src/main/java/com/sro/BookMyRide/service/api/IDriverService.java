package com.sro.BookMyRide.service.api;

import com.sro.BookMyRide.dto.DriverStatusRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;


public interface IDriverService {

    @Transactional
    void setAvailability(Long driverId, boolean available, Double lat, Double lng);

    @Transactional
    void updateLocation(Long driverId, Double lat, Double lng);

    String updateDriverStatus(DriverStatusRequest req);
    Map<String, Object> getDriverStatus(String email);

    void updateStatus(String email, String status);
    String getStatus(String email);
}
