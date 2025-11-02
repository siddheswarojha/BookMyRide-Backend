package com.sro.BookMyRide.service.api;

import com.sro.BookMyRide.dto.Login;
import com.sro.BookMyRide.model.Register;
import com.sro.BookMyRide.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;


public interface IUserService extends UserDetailsService {
    Object registerUser(Register r);
    Object loginUser(Login login);
    User findByEmail(String email);
    boolean matchesPassword(String raw, String encoded);
}
