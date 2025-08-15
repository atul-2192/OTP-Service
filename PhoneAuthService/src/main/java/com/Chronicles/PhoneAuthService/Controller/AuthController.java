package com.Chronicles.PhoneAuthService.Controller;



import com.Chronicles.PhoneAuthService.Dto.OtpRequest;
import com.Chronicles.PhoneAuthService.Dto.OtpVerifyRequest;
import com.Chronicles.PhoneAuthService.Service.JWTService;
import com.Chronicles.PhoneAuthService.Service.OTPService;
import jakarta.validation.Valid;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final OTPService otpService;
    private final JWTService jwtService;

    public AuthController(OTPService otpService, JWTService jwtService) {
        this.otpService = otpService;
        this.jwtService = jwtService;
    }

    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@Valid @RequestBody OtpRequest req) {
        otpService.createAndSendOTP(req.getPhoneNumber());
        return ResponseEntity.ok().body("{\"message\":\"OTP sent\"}");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@Valid @RequestBody OtpVerifyRequest req) {
        if (otpService.validateOTP(req.getPhoneNumber(), req.getOtp())) {
            otpService.deleteOTP(req.getPhoneNumber());
            String token = jwtService.generateToken(req.getPhoneNumber());
            return ResponseEntity.ok().body("{\"token\":\"" + token + "\"}");
        }
        return ResponseEntity.status(401).body("{\"error\":\"Invalid OTP\"}");
    }
}
