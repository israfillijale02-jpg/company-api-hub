package com.jale.company_api_hub.service;

import com.jale.company_api_hub.dto.JwtCredentials;
import com.jale.company_api_hub.model.AdminUser;
import com.jale.company_api_hub.model.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class JwtService {


    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.access-token-expiration}")
    private long accessTokenExpiration;

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;


    public String generateAccessToken(UserDetails user) {

        AdminUser admin = (AdminUser) user;

        return Jwts.builder()
                .header()
                .add("type", "ACCESS")
                .and()
                .id(UUID.randomUUID().toString())
                .subject(admin.getEmail())
                .claim("userId", admin.getId())
                .claim("role", admin.getRole())
                .claim("companyId", admin.getCompany().getId())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + accessTokenExpiration))
                .signWith(getSigningKey())
                .compact();
    }

    public String generateRefreshToken(UserDetails user) {
        return Jwts.builder()
                .header()
                .add("type", "REFRESH")
                .and()
                .id(UUID.randomUUID().toString())
                .subject(user.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + refreshTokenExpiration))
                .signWith(getSigningKey())
                .compact();
    }

    public JwtCredentials extractCredentials(String token){
        Claims claims = extractClaims(token);

        return JwtCredentials.builder()
                .id(claims.getId())
                .sub(claims.getSubject())
                .userId(claims.get("userId", Integer.class))
                .role(claims.get("role", String.class))
                .companyId(claims.get("companyId", Integer.class))
                .build();
    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    public boolean isValid(String token) {
        return !extractClaims(token).getExpiration().before(new Date());
    }




    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }



}
