package com.sro.BookMyRide.service.impl;

import com.sro.BookMyRide.dto.RequestRideDTO;
import com.sro.BookMyRide.dto.RideResponse;
import com.sro.BookMyRide.model.RideRequest;
import com.sro.BookMyRide.model.Trip;
import com.sro.BookMyRide.model.User;
import com.sro.BookMyRide.repository.RideRequestRepo;
import com.sro.BookMyRide.repository.TripRepo;
import com.sro.BookMyRide.repository.UserRepository;
import com.sro.BookMyRide.service.api.IRideService;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class RideServiceImpl implements IRideService {

    private final RideRequestRepo rideRequestRepo;
    private final TripRepo tripRepo;
    private final UserRepository userRepo;
    private final EntityManager em;

    public RideServiceImpl(RideRequestRepo rideRequestRepo, TripRepo tripRepo,
                           UserRepository userRepo, EntityManager em) {
        this.rideRequestRepo = rideRequestRepo;
        this.tripRepo = tripRepo;
        this.userRepo = userRepo;
        this.em = em;
    }

    @Override
    @Transactional
    public RideResponse requestRide(RequestRideDTO dto, String idempotencyKey) {


        if (idempotencyKey != null) {
            Optional<RideRequest> existing = rideRequestRepo.findByIdempotencyKey(idempotencyKey);
            if (existing.isPresent()) {
                RideRequest rr = existing.get();
                Trip t = tripRepo.findByRideRequestId(rr.getId()).orElse(null);

                return new RideResponse(
                        rr.getId(),
                        (t != null ? t.getId() : null),
                        (t != null ? t.getDriver().getId() : null),
                        (t != null ? "DRIVER_ASSIGNED" : "WAITING"),
                        (t != null ? t.getStatus() : rr.getStatus()),
                        null
                );
            }
        }


        RideRequest rr = new RideRequest();
        rr.setRider(em.getReference(User.class, dto.riderId()));
        rr.setPickupLat(dto.pickupLat());
        rr.setPickupLng(dto.pickupLng());
        rr.setDestLat(dto.destLat());
        rr.setDestLng(dto.destLng());
        rr.setIdempotencyKey(idempotencyKey);
        rr.setRequestedAt(Timestamp.from(Instant.now()));
        rr.setStatus("SEARCHING");
        rideRequestRepo.saveAndFlush(rr);


        List<User> drivers = userRepo.findAvailableDrivers();

        User nearestDriver = drivers.stream()
                .filter(d -> "AVAILABLE".equals(d.getStatus()))
                .filter(d ->
                        distance(
                                dto.pickupLat().doubleValue(), dto.pickupLng().doubleValue(),
                                d.getLat().doubleValue(), d.getLng().doubleValue()
                        ) <= 2.0
                )
                .min(Comparator.comparingDouble(d ->
                        distance(
                                dto.pickupLat().doubleValue(), dto.pickupLng().doubleValue(),
                                d.getLat().doubleValue(), d.getLng().doubleValue()
                        )
                ))
                .orElse(null);


        if (nearestDriver == null) {
            return new RideResponse(
                    rr.getId(),
                    null,
                    null,
                    "NO_DRIVER",
                    "SEARCHING",
                    null
            );
        }


        nearestDriver.setStatus("ON_RIDE");
        userRepo.save(nearestDriver);

        Trip trip = new Trip();
        trip.setRideRequest(rr);
        trip.setDriver(nearestDriver);
        trip.setStatus("ASSIGNED");
        tripRepo.save(trip);

        rr.setStatus("ASSIGNED");

        return new RideResponse(
                rr.getId(),
                trip.getId(),
                nearestDriver.getId(),
                "DRIVER_ASSIGNED",
                "ASSIGNED",
                null
        );
    }


    private double distance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    @Override
    @Transactional(readOnly = true)
    public RideResponse getRideStatus(Long rideRequestId) {
        RideRequest rr = rideRequestRepo.findById(rideRequestId).orElseThrow();
        Trip t = tripRepo.findByRideRequestId(rideRequestId).orElse(null);

        return new RideResponse(
                rr.getId(),
                (t != null ? t.getId() : null),
                (t != null ? t.getDriver().getId() : null),
                (t != null ? "ON_TRIP" : "WAITING"),
                rr.getStatus(),
                null
        );
    }

    @Override
    @Transactional
    public void cancelRide(Long rideRequestId) {
        RideRequest rr = rideRequestRepo.findById(rideRequestId).orElseThrow();

        if ("ASSIGNED".equals(rr.getStatus())) {
            Trip trip = tripRepo.findByRideRequestId(rideRequestId).orElseThrow();
            trip.setStatus("CANCELLED");

            User driver = trip.getDriver();
            driver.setStatus("AVAILABLE");
            userRepo.save(driver);
        }

        rr.setStatus("CANCELLED");
    }
}
