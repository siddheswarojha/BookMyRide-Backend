package com.sro.BookMyRide.controller;

import com.sro.BookMyRide.dto.DriverStatusRequest;
import com.sro.BookMyRide.service.api.IDriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {

    private final IDriverService driverService;

    public DriverController(IDriverService driverService) {
        this.driverService = driverService;
    }

    @GetMapping("/status")
    public ResponseEntity<?> getDriverStatus(@RequestParam String email) {
        return ResponseEntity.ok(driverService.getDriverStatus(email));
    }

    @PutMapping("/status")
    public ResponseEntity<?> updateDriverStatus(@RequestBody DriverStatusRequest request) {
        return ResponseEntity.ok(driverService.updateDriverStatus(request));
    }
}
