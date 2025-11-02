package com.sro.BookMyRide.dto;

public record AuthResponse(String token, String userId, String email, String role) {}
