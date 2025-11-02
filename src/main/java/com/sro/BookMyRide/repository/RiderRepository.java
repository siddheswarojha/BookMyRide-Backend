package com.sro.BookMyRide.repository;

import com.sro.BookMyRide.model.Rider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiderRepository extends JpaRepository<Rider, Long> {
}
