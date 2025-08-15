package com.Chronicles.PhoneAuthService.Repository;


import com.Chronicles.PhoneAuthService.Entity.OTPEntry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class MySqlOTPRepository implements OTPRepository {

    private static final Logger log = LoggerFactory.getLogger(MySqlOTPRepository.class);
    private final OTPJpaRepository jpaRepository;

    public MySqlOTPRepository(OTPJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(String phoneNumber, String otp, long ttlSeconds) {
        OTPEntry entry = new OTPEntry();
        entry.setPhoneNumber(phoneNumber);
        entry.setOtp(otp);
        entry.setExpiryTime(System.currentTimeMillis() + ttlSeconds * 1000);
        jpaRepository.save(entry);
        log.info("OTP saved for phone: {}", phoneNumber);
    }

    @Override
    public String find(String phoneNumber) {
        return jpaRepository.findValidOTP(phoneNumber, System.currentTimeMillis())
                .map(OTPEntry::getOtp)
                .orElse(null);
    }

    @Override
    public void delete(String phoneNumber) {
        jpaRepository.deleteById(phoneNumber);
        log.info("OTP deleted for phone: {}", phoneNumber);
    }
}
