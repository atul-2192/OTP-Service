package com.Chronicles.PhoneAuthService.Service;


import com.Chronicles.PhoneAuthService.Security.JwtUtils;
import org.springframework.stereotype.Service;

@Service
public class JWTService {
    private final JwtUtils jwtUtils;
    public JWTService(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }
    public String generateToken(String phoneNumber) {
        return jwtUtils.generateForSubject(phoneNumber);
    }
}
