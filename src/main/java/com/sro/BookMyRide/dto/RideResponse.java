package com.sro.BookMyRide.dto;

import java.util.List;

public record RideResponse(
        Long rideRequestId,
        Long tripId,
        Long driverId,
        String driverStatus,
        String tripStatus,
        List<Long> notifiedDriverIds
) {}
