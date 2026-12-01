package com.Distro.sys.security.jwt;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import com.Distro.sys.projections.JwtPayloadProjection;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Configuration
public class Jwt {
    private String SecretKeyValue;

    public Jwt(@Value("${jwt.secret-key}") String SecretKeyValueParse) {
        this.SecretKeyValue = SecretKeyValueParse;
    }

    public SecretKey GenerateKey() {
        byte[] keyBytes = Decoders.BASE64URL.decode(SecretKeyValue);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String GenerateJwtAccessToken(JwtPayloadProjection jwtPayloadProjection) {
        return Jwts
                .builder()
                .signWith(GenerateKey())
                .subject(jwtPayloadProjection.userName())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .compact();
    }

    private boolean TokenIsExpired(String Token) {
        return ExtractClaims(Token)
                .getExpiration()
                .before(new Date(System.currentTimeMillis()));
    }

    private boolean IsUserNameCorrect(String Token, JwtPayloadProjection jwtPayloadProjection) {
        return ExtractClaims(Token)
                .getSubject()
                .equals(jwtPayloadProjection.userName());
    }

    public String GetUserName(String Token) {
        return ExtractClaims(Token)
                .getSubject();
    }

    public boolean IsTokenValid(String Token, JwtPayloadProjection jwtPayloadProjection) {
        return !TokenIsExpired(Token) && IsUserNameCorrect(Token, jwtPayloadProjection);
    }

    private Claims ExtractClaims(String Token) {
        return Jwts
                .parser()
                .verifyWith(GenerateKey())
                .build()
                .parseSignedClaims(Token)
                .getPayload();
    }
}
