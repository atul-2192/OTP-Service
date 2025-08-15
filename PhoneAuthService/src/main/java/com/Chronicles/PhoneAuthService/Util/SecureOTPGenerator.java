package com.Chronicles.PhoneAuthService.Util;


import java.security.SecureRandom;

public class SecureOTPGenerator {

    private static final SecureRandom secureRandom = new SecureRandom();

    public static String generate(int length) {
        if (length < 4) throw new IllegalArgumentException("OTP length must be >= 4");
        int min = (int) Math.pow(10, length - 1);
        int max = (int) Math.pow(10, length) - 1;
        return String.valueOf(min + secureRandom.nextInt(max - min + 1));
    }
}
