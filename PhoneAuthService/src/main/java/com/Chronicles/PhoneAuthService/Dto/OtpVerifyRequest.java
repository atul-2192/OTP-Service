package com.Chronicles.PhoneAuthService.Dto;





import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OtpVerifyRequest {
    @NotBlank
    @Pattern(regexp = "^[+]?[0-9]{8,15}$", message = "Invalid phone number")
    private String phoneNumber;

    @NotBlank
    @Pattern(regexp = "^[0-9]{4,8}$", message = "Invalid OTP format")
    private String otp;


}
