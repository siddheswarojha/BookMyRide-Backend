package com.sro.BookMyRide.repository;
import com.sro.BookMyRide.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TripRepo extends JpaRepository<Trip, Long> {
    Optional<Trip> findByRideRequestId(Long rideRequestId);
}
