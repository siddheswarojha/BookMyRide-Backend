package com.sro.BookMyRide.repository;

import com.sro.BookMyRide.model.RideRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface RideRequestRepo extends JpaRepository<RideRequest, Long> {

    Optional<RideRequest> findByIdempotencyKey(String idempotencyKey);

    List<RideRequest> findByRiderId(Long riderId);

    Optional<RideRequest> findTopByRiderIdOrderByRequestedAtDesc(Long riderId);
}
