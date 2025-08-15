package com.Chronicles.PhoneAuthService.Service;


import com.twilio.rest.api.v2010.account.Message;

import com.twilio.type.PhoneNumber;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TwilioService {

    private static final Logger log = LoggerFactory.getLogger(TwilioService.class);

    @Value("${twilio.fromNumber}")
    private String fromNumber;

    public void sendSMS(String to, String message) {
        Message.creator(new PhoneNumber(to), new PhoneNumber(fromNumber), message).create();
        log.info("SMS sent to: {}", to);
    }
}
