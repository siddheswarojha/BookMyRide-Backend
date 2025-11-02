package com.sro.BookMyRide.repository;

import com.sro.BookMyRide.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query(value = """
    SELECT * FROM users
    WHERE role = 'DRIVER'
      AND status = 'AVAILABLE'
      AND lat IS NOT NULL
      AND lng IS NOT NULL
    ORDER BY ((lat - :lat) * (lat - :lat)) + ((lng - :lng) * (lng - :lng))
    LIMIT 1
    FOR UPDATE SKIP LOCKED
""", nativeQuery = true)
    Optional<User> lockNearestAvailableDriver(
            @Param("lat") Double lat,
            @Param("lng") Double lng
    );

    @Query("SELECT u FROM User u WHERE u.role = 'DRIVER' AND u.status = 'AVAILABLE'")
    List<User> findAvailableDrivers();




}
