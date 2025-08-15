package com.Chronicles.PhoneAuthService.Repository;

import com.Chronicles.PhoneAuthService.Entity.OTPEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface OTPJpaRepository extends JpaRepository<OTPEntry,String> {
    /**
     * Finds a valid OTP entry for the given phone number.
     *
     * @param phoneNumber the phone number to search for
     * @param now the current time in milliseconds to check against expiry
     * @return an Optional containing the OTPEntry if found and valid, or empty if not found or expired
     */
    @Query("SELECT o FROM OTPEntry o WHERE o.phoneNumber = :phoneNumber AND o.expiryTime > :now")
    Optional<OTPEntry> findValidOTP(String phoneNumber, long now);
}
