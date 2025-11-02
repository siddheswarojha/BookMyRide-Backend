package com.sro.BookMyRide.service.impl;

import com.sro.BookMyRide.dto.AuthResponse;
import com.sro.BookMyRide.dto.Login;
import com.sro.BookMyRide.model.Register;
import com.sro.BookMyRide.model.Rider;
import com.sro.BookMyRide.model.User;
import com.sro.BookMyRide.repository.RiderRepository;
import com.sro.BookMyRide.repository.UserRepository;
import com.sro.BookMyRide.security.JwtUtil;
import com.sro.BookMyRide.service.api.IUserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository repo;
    private final RiderRepository riderRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository repo, RiderRepository riderRepo, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.repo = repo;
        this.riderRepo = riderRepo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }


    @Override
    public Object loginUser(Login login) {
        User u = repo.findByEmail(login.email())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!encoder.matches(login.password(), u.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtUtil.generateTokenWithRole(u.getEmail(), u.getRole());

        return new AuthResponse(token, u.getId().toString(), u.getEmail(), u.getRole());
    }

    @Override
    public Object registerUser(Register r) {
        User u = new User(
                r.getName(),
                r.getEmail(),
                encoder.encode(r.getPassword()),
                r.getRole().toUpperCase()
        );

        u.setPhone(r.getPhone());

        if ("DRIVER".equalsIgnoreCase(r.getRole())) {
            u.setVehicleNumber(r.getVehicle_number());
            u.setStatus("OFFLINE");
            u.setLat(r.getLat());
            u.setLng(r.getLng());
        }

        repo.save(u);

        // Save Rider profile
        if ("RIDER".equalsIgnoreCase(r.getRole())) {
            Rider rider = new Rider();
            rider.setName(r.getName());
            rider.setPhone(r.getPhone());
            riderRepo.save(rider);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registered Successfully");
        response.put("email", r.getEmail());
        response.put("role", r.getRole().toUpperCase());

        return response;
    }

    @Override
    public User findByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }

    @Override
    public boolean matchesPassword(String raw, String encoded) {
        return encoder.matches(raw, encoded);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().toUpperCase())
                .build();
    }
}
