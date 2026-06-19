package com.cts.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final String SECRET ="mySecretKeymySecretKeymySecretKey123456";

    public String extractUsername(String token){

        return extractClaims(token)
                .getSubject();
    }

    public String generateToken(UserDetails user){

        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()
                                        + 86400000))
                .signWith(getKey()) .compact();
    }

    private Claims extractClaims(String token){

        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getKey(){

        return Keys.hmacShaKeyFor(
                SECRET.getBytes());
    }

    public boolean isValid(
            String token,
            UserDetails user){

        return extractUsername(token)
                .equals(user.getUsername());
    }
}

