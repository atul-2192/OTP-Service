package com.Chronicles.PhoneAuthService.Util;



public final class PhoneMasker {
    private PhoneMasker() {}
    public static String mask(String phone) {
        if (phone == null || phone.length() < 4) return "****";
        String last4 = phone.substring(phone.length() - 4);
        return "******" + last4;
    }
}

