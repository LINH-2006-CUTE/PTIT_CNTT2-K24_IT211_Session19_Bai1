package com.example.b1;

import com.example.b1.service.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class B1Application {

    public static void main(String[] args) {
        TokenService tokenService = new TokenService();
        String username = "khach_hang_01";
        String token = tokenService.generateAccessToken(username);
        System.out.println("Token: " + token);
        Claims claims = Jwts.parser().verifyWith(tokenService.SECRET_KEY).build().parseSignedClaims(token).getPayload();
        long issuedAtMs = claims.getIssuedAt().getTime();
        long expirationMs = claims.getExpiration().getTime();
        long durationMs = expirationMs - issuedAtMs;
        long durationMinutes = TimeUnit.MILLISECONDS.toSeconds(durationMs);
        System.out.println("Issued At: " + claims.getIssuedAt());
        System.out.println("Expiration: " + claims.getExpiration());
        System.out.println("Duration (minutes): " + durationMinutes);

        if (durationMinutes == 10) {
            System.out.println("TEST PASSED!");
        } else {
            System.out.println("TEST FAILED!");
        }
    }
}
