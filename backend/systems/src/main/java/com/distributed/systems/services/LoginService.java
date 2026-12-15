package com.distributed.systems.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.distributed.systems.DTO.API_RESPONSE.ApiRes;
import com.distributed.systems.errors.UserNotFound;
import com.distributed.systems.projections.UserProjection;
import com.distributed.systems.repositories.UserRepo;
import com.distributed.systems.security.JwtService;

@Service
public class LoginService {
    private UserRepo userRepo;
    private BCryptPasswordEncoder bcryptPassEncoder;
    private JwtService jwtService;

    public LoginService(@Qualifier("passwordEncoderSys") BCryptPasswordEncoder bcryptPassEncoder, UserRepo userRepo,
            JwtService jwtService) {
        this.userRepo = userRepo;
        this.bcryptPassEncoder = bcryptPassEncoder;
        this.jwtService = jwtService;
    }

    public ApiRes<?> LoginUser(String email, String password) {
        UserProjection userFound = userRepo.findUserProjectionByEmail(email).orElseThrow(() -> new UserNotFound());
        if (!bcryptPassEncoder.matches(password, userFound.password())) {
            throw new UserNotFound();
        }
        ApiRes<String> res = new ApiRes<>();
        res.setData(email);
        res.setMessage("user logged in successfully");
        res.setStatus(HttpStatus.OK);
        res.setToken(jwtService.generateAccessToken(email, userFound.userRoles()));
        return res;
    }
}
