package com.Chronicles.PhoneAuthService.Repository;

public interface OTPRepository {
    void save(String phoneNumber, String otp, long ttlSeconds);
    String find(String phoneNumber);
    void delete(String phoneNumber);
}
