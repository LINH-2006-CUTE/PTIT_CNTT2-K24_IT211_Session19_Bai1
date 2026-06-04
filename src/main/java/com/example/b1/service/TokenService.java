package com.example.b1.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Service
public class TokenService {

    private final String SECRET_KEY_STRING = "chuoi-bi-mat-sieu-cap-vip-pro-e-commerce-b1-2026";
    private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes(StandardCharsets.UTF_8));

    private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.MINUTES.toMillis(15);

    public String generateAccessToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(SECRET_KEY)
                .compact();
    }

    public static void main(String[] args) {
        TokenService tokenService = new TokenService();
        String username = "khach_hang_01";

        String token = tokenService.generateAccessToken(username);
        System.out.println("Token: " + token);

        Claims claims = Jwts.parser().verifyWith(tokenService.SECRET_KEY).build().parseSignedClaims(token).getPayload();

        long issuedAtMs = claims.getIssuedAt().getTime();
        long expirationMs = claims.getExpiration().getTime();
        long durationMs = expirationMs - issuedAtMs;
        long durationMinutes = TimeUnit.MILLISECONDS.toMinutes(durationMs);

        System.out.println("Issued At: " + claims.getIssuedAt());
        System.out.println("Expiration: " + claims.getExpiration());
        System.out.println("Duration (ms): " + durationMs);
        System.out.println("Duration (minutes): " + durationMinutes);

        if (durationMinutes == 15) {
            System.out.println("TEST PASSED! Access Token het han sau dung 15 phut.");
        } else {
            System.out.println("TEST FAILED!");
        }
    }
}