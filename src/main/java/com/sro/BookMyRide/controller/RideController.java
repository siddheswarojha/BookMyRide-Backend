package com.sro.BookMyRide.controller;

import com.sro.BookMyRide.dto.AvailabilityDTO;
import com.sro.BookMyRide.dto.RequestRideDTO;
import com.sro.BookMyRide.dto.RideResponse;
import com.sro.BookMyRide.dto.UpdateLocationDTO;
import com.sro.BookMyRide.service.api.IDriverService;
import com.sro.BookMyRide.service.api.IRideService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final IRideService rideService;
    private final IDriverService driverService;

    public RideController(IRideService rideService, IDriverService driverService) {
        this.rideService = rideService;
        this.driverService = driverService;
    }

    @PostMapping("/rides")
    public ResponseEntity<RideResponse> requestRide(
            @Valid @RequestBody RequestRideDTO body,
            @RequestHeader(value = "Idempotency-Key", required = false) String idemKey) {
        return ResponseEntity.ok(rideService.requestRide(body, idemKey));
    }

    @GetMapping("/rides/{id}")
    public ResponseEntity<RideResponse> rideStatus(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.getRideStatus(id));
    }

    @PatchMapping("/rides/{id}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        rideService.cancelRide(id);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/drivers/{id}/availability")
    public ResponseEntity<Void> availability(@PathVariable Long id, @Valid @RequestBody AvailabilityDTO dto) {
        driverService.setAvailability(id, dto.available(), dto.lat(), dto.lng());
        return ResponseEntity.accepted().build();
    }

    @PatchMapping("/drivers/{id}/location")
    public ResponseEntity<Void> updateLoc(@PathVariable Long id, @Valid @RequestBody UpdateLocationDTO dto) {
        driverService.updateLocation(id, dto.lat(), dto.lng());
        return ResponseEntity.accepted().build();
    }
}
