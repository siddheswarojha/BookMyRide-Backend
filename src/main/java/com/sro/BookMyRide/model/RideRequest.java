package com.sro.BookMyRide.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Entity
@Table(
        name = "ride_requests",
        indexes = {
                @Index(name = "idx_ride_requests_idempotency", columnList = "idempotency_key"),
                @Index(name = "idx_ride_requests_rider", columnList = "rider_id")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uc_ride_requests_idempotency", columnNames = {"idempotency_key"})
        }
)
public class RideRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rider_id", nullable = false)
    private User rider;

    @Column(name = "pickup_lat", precision = 9, scale = 6, nullable = false)
    private BigDecimal pickupLat;

    @Column(name = "pickup_lng", precision = 9, scale = 6, nullable = false)
    private BigDecimal pickupLng;

    @Column(name = "dest_lat", precision = 9, scale = 6, nullable = false)
    private BigDecimal destLat;

    @Column(name = "dest_lng", precision = 9, scale = 6, nullable = false)
    private BigDecimal destLng;

    @Column(name = "status", length = 16, nullable = false)
    private String status; // PENDING / ASSIGNED / CANCELLED

    @Column(name = "idempotency_key", length = 128, unique = true)
    private String idempotencyKey;

    @Column(name = "requested_at", nullable = false)
    private Timestamp requestedAt;

    @Column(name = "notified_driver_ids", columnDefinition = "TEXT")
    private String notifiedDriverIds;

    @PrePersist
    void prePersist() {
        if (status == null) status = "PENDING";
        if (requestedAt == null) requestedAt = Timestamp.from(Instant.now());
    }
    public void setNotifiedDriverIds(String ids) {
        this.notifiedDriverIds = ids;
    }

    public List<Long> getNotifiedDriverIds() {
        if (notifiedDriverIds == null || notifiedDriverIds.isEmpty()) return List.of();
        return Arrays.stream(notifiedDriverIds.split(","))
                .map(Long::parseLong)
                .toList();
    }


    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getRider() { return rider; }
    public void setRider(User rider) { this.rider = rider; }

    public BigDecimal getPickupLat() { return pickupLat; }
    public void setPickupLat(BigDecimal pickupLat) { this.pickupLat = pickupLat; }

    public BigDecimal getPickupLng() { return pickupLng; }
    public void setPickupLng(BigDecimal pickupLng) { this.pickupLng = pickupLng; }

    public BigDecimal getDestLat() { return destLat; }
    public void setDestLat(BigDecimal destLat) { this.destLat = destLat; }

    public BigDecimal getDestLng() { return destLng; }
    public void setDestLng(BigDecimal destLng) { this.destLng = destLng; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getIdempotencyKey() { return idempotencyKey; }
    public void setIdempotencyKey(String idempotencyKey) { this.idempotencyKey = idempotencyKey; }

    public Timestamp getRequestedAt() { return requestedAt; }
    public void setRequestedAt(Timestamp requestedAt) { this.requestedAt = requestedAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RideRequest)) return false;
        RideRequest that = (RideRequest) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
