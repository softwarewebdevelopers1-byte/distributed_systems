package com.distributed.systems.security;

import java.util.Date;
import java.util.List;
import java.util.Set;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.distributed.systems.enums.UserRoles;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {
    private String secretKey;

    public JwtService(@Value("${security.jwt-secret-key}") String secretKeyPair) {
        this.secretKey = secretKeyPair;
    }

    private SecretKey secretKeyGen() {
        byte[] securityByte = secretKey.getBytes();
        return Keys.hmacShaKeyFor(securityByte);
    }

    public String generateAccessToken(String email, Set<UserRoles> userRoles) {
        List<?> userRolesOnJwt = userRoles.stream().map(
                r -> {
                    return "ROLE_" + r.name();
                }).toList();
        return Jwts
                .builder()
                .signWith(secretKeyGen())
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() * 864000))
                .claim("roles", userRolesOnJwt)
                .compact();
    }

    private Date getJwtAccessTokenExpiration(String token) {
        return getAccessTokenClaims(token)
                .getExpiration();
    }

    public String getUserEmail(String token) {
        return getAccessTokenClaims(token)
                .getSubject();
    }

    public boolean validateAccessToken(String token, String email) {
        return getUserEmail(token).equalsIgnoreCase(email)
                && getJwtAccessTokenExpiration(token).after(new Date(System.currentTimeMillis()));
    }

    private Claims getAccessTokenClaims(String token) {
        return Jwts
                .parser()
                .verifyWith(secretKeyGen())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public List<?> getUserRoles(String token) {
        return getAccessTokenClaims(token)
                .get("roles", List.class);
    }
}
