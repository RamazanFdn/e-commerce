package com.ecommerce.jwt;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${JWT_SECRET_KEY}")
    private String jwtSecretKey;

    public String generateToken(String username) {

        return Jwts.builder().subject(username)
                .signWith(secretKeyGenerator(jwtSecretKey))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 48))
                .compact();

    }

    private Claims extractToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(secretKeyGenerator(jwtSecretKey))
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims;
    }

    public String getUsernameFromToken(String token) {

        Claims claims = extractToken(token);
        return claims.getSubject();
    }

    private boolean isExpired(String token) {

        Claims claims = extractToken(token);
        return claims.getExpiration().before(new Date());
    }

    public boolean isTokenValid(String token, String username) {

        return username.equals(getUsernameFromToken(token)) && !isExpired(token);

    }

    private SecretKey secretKeyGenerator(String key) {
        return Keys.hmacShaKeyFor(key.getBytes(StandardCharsets.UTF_8));
    }

}
