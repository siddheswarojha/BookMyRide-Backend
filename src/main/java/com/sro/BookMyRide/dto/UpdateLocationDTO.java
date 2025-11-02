package com.sro.BookMyRide.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record UpdateLocationDTO(
        @NotNull Double lat,
        @NotNull Double lng
) {}
