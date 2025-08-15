package com.Chronicles.PhoneAuthService.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/me")
public class UserController {
    @GetMapping
    public ResponseEntity<?> me(Authentication auth) {
        return ResponseEntity.ok("{\"subject\":\"" + (auth != null ? auth.getName() : "anonymous") + "\"}");
    }
}
