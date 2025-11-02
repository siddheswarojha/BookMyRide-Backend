package com.sro.BookMyRide.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record AvailabilityDTO(
        @NotNull Boolean available,
        Double lat,
        Double lng
) {}
