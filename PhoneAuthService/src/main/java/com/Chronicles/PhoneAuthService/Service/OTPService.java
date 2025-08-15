package com.Chronicles.PhoneAuthService.Service;


import com.Chronicles.PhoneAuthService.Repository.OTPRepository;
import com.Chronicles.PhoneAuthService.Util.PhoneMasker;
import com.Chronicles.PhoneAuthService.Util.SecureOTPGenerator;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OTPService {
    private static final Logger log = LoggerFactory.getLogger(OTPService.class);

    private final OTPRepository otpRepository;
    private final TwilioService twilioService;

    public OTPService(OTPRepository otpRepository, TwilioService twilioService) {
        this.otpRepository = otpRepository;
        this.twilioService = twilioService;
    }

    public void createAndSendOTP(String phoneNumber) {

        String otp = SecureOTPGenerator.generate(6);
        otpRepository.save(phoneNumber, otp, 300);
        log.info("OTP generated for phoneMasked={} ttlSec={}", PhoneMasker.mask(phoneNumber), 300);
        twilioService.sendSMS(
                phoneNumber,
                "Dear user, your OTP for login is: " + otp +
                        ". This code is valid for 5 minutes. " +
                        "Do not share it with anyone. - Chronicles Team"
        );

    }

    public boolean validateOTP(String phoneNumber, String otp) {
        String stored = otpRepository.find(phoneNumber);
        boolean ok = stored != null && stored.equals(otp);
        log.info("OTP validation result={} for phoneMasked={}", ok, PhoneMasker.mask(phoneNumber));
        return ok;
    }

    public void deleteOTP(String phoneNumber) {
        otpRepository.delete(phoneNumber);
        log.debug("OTP entry deleted for phoneMasked={}", PhoneMasker.mask(phoneNumber));
    }
}
