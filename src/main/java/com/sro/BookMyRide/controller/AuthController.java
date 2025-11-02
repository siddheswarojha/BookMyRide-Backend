package com.sro.BookMyRide.controller;

import com.sro.BookMyRide.dto.Login;
import com.sro.BookMyRide.model.Register;
import com.sro.BookMyRide.service.api.IUserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final IUserService service;

    public AuthController(IUserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody Register r) {
        return ResponseEntity.ok(service.registerUser(r));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login r) {
        return ResponseEntity.ok(service.loginUser(r));
    }
}
