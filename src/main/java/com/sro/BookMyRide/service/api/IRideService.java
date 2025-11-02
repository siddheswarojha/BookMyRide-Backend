
package com.sro.BookMyRide.service.api;


import com.sro.BookMyRide.dto.RequestRideDTO;
import com.sro.BookMyRide.dto.RideResponse;

public interface IRideService {
    RideResponse requestRide(RequestRideDTO dto, String idempotencyKey);
    RideResponse getRideStatus(Long rideRequestId);   // optional helper
    void cancelRide(Long rideRequestId);              // optional
}
