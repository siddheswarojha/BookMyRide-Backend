package com.sro.BookMyRide.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record RequestRideDTO(
        @NotNull Long riderId,
        @NotNull BigDecimal pickupLat,
        @NotNull BigDecimal pickupLng,
        @NotNull BigDecimal destLat,
        @NotNull BigDecimal destLng
) {}
