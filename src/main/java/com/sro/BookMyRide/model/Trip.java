package com.sro.BookMyRide.model;

import jakarta.persistence.*;
import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "trips",
        indexes = {
                @Index(name = "idx_trips_driver", columnList = "driver_id"),
                @Index(name = "idx_trips_ride_request", columnList = "ride_request_id")
        })
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ride_request_id", nullable = false, unique = true)
    private RideRequest rideRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private User driver;

    @Column(nullable = false, length = 24)
    private String status;

    @Column(name = "fare_cents")
    private Integer fareCents;

    @Column(name = "started_at")
    private Timestamp startedAt;

    @Column(name = "ended_at")
    private Timestamp endedAt;



    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public RideRequest getRideRequest() { return rideRequest; }
    public void setRideRequest(RideRequest rideRequest) { this.rideRequest = rideRequest; }

    public User getDriver() { return driver; }
    public void setDriver(User driver) { this.driver = driver; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getFareCents() { return fareCents; }
    public void setFareCents(Integer fareCents) { this.fareCents = fareCents; }

    public Timestamp getStartedAt() { return startedAt; }
    public void setStartedAt(Timestamp startedAt) { this.startedAt = startedAt; }

    public Timestamp getEndedAt() { return endedAt; }
    public void setEndedAt(Timestamp endedAt) { this.endedAt = endedAt; }

    @Override
    public String toString() {
        return "Trip{" +
                "id=" + id +
                ", rideRequestId=" + (rideRequest != null ? rideRequest.getId() : null) +
                ", driverId=" + (driver != null ? driver.getId() : null) +
                ", status='" + status + '\'' +
                ", fareCents=" + fareCents +
                ", startedAt=" + startedAt +
                ", endedAt=" + endedAt +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Trip)) return false;
        Trip trip = (Trip) o;
        return Objects.equals(id, trip.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
