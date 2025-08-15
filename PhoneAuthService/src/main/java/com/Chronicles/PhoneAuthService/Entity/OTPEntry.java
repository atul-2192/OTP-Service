package com.Chronicles.PhoneAuthService.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "otp_store")
public class OTPEntry {

    @Id
    private String phoneNumber;
    private String otp;
    private long expiryTime;

}
