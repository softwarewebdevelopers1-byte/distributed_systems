package com.Distro.sys.services;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Distro.sys.DTO.LoginRes;
import com.Distro.sys.enums.ExceptionsMessages;
import com.Distro.sys.enums.RedisPrefixes;
import com.Distro.sys.errors.UserNotFoundException;
import com.Distro.sys.projections.LoginProjection;
import com.Distro.sys.repositories.UserRepo;
import com.Distro.sys.security.jwt.Jwt;
import com.Distro.sys.services.redis.RedisService;

@Service
public class LoginService {
    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;
    private RedisService redis;
    private Jwt jwtService;

    public LoginService(UserRepo userRepo, @Qualifier("PassBcrypt") PasswordEncoder passwordEncoder, Jwt jwt,
            RedisService redisService) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        jwtService = jwt;
        this.redis = redisService;
    }

    public LoginRes LoginUser(String email, String Password) {
        LoginProjection loginProjection = userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(ExceptionsMessages.UserNotFound.toString()));
        if (!passwordEncoder.matches(Password, loginProjection.passwordHash())) {
            throw new UserNotFoundException(ExceptionsMessages.UserNotFound.toString());
        }
        String prefix = RedisPrefixes.AUTH_TOKEN_PREFIX.toString() + loginProjection.email();
        LoginRes res = new LoginRes();
        String token = jwtService.GenerateJwtAccessToken(loginProjection.email());
        redis.saveKeyObjectWithTtl(prefix, token, Duration.ofHours(1));
        res.setEmail(loginProjection.email());
        res.setToken(token);
        ;
        ;
        return res;
    }

}
