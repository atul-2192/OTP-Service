package com.Chronicles.PhoneAuthService.Security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

@Component
public class JwtUtils {
    private final SecretKey secretKey;
    private final String issuer;
    private final String audience;
    private final long ttlSeconds;
    private final long clockSkewSeconds;

    public JwtUtils(@Value("${security.jwt.secret}") String secretBase64,
                    @Value("${security.jwt.issuer}") String issuer,
                    @Value("${security.jwt.audience}") String audience,
                    @Value("${security.jwt.access-token-ttl-seconds}") long ttlSeconds,
                    @Value("${security.jwt.clock-skew-seconds}") long clockSkewSeconds) {
        this.secretKey = Keys.hmacShaKeyFor(io.jsonwebtoken.io.Decoders.BASE64.decode(secretBase64));
        this.issuer = issuer;
        this.audience = audience;
        this.ttlSeconds = ttlSeconds;
        this.clockSkewSeconds = clockSkewSeconds;
    }

    public String generateForSubject(String subject) {
        Instant now = Instant.now();
        return Jwts.builder()
                .setSubject(subject)
                .setIssuer(issuer)
                .setAudience(audience)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public Jws<Claims> parse(String token) {
        return Jwts.parserBuilder()
                .requireAudience(audience)
                .requireIssuer(issuer)
                .setAllowedClockSkewSeconds(clockSkewSeconds)
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token);
    }
}

