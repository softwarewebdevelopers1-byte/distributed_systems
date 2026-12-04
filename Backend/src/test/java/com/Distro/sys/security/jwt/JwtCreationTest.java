package com.Distro.sys.security.jwt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Distro.sys.projections.JwtPayloadProjection;

@ExtendWith(MockitoExtension.class)
public class JwtCreationTest {
    private Jwt jwt;
    private String SecretKeyValueParse;
    private JwtPayloadProjection jwtPayloadProjection;

    @BeforeEach
    void setJwt() {
        SecretKeyValueParse = "a40d64c74ec57131b7f81920d96ebd279e9be5099af2c3817326c7b7fdbdc83298a9f62d266e5fe8f763a5baf964001502d4e96b10d02bcbfb03be94e4479de6";
        jwt = new Jwt(SecretKeyValueParse);
        jwtPayloadProjection = new JwtPayloadProjection("Test User");
    }

    @Test
    public void GenerateAccessToken() {
        System.out.println("Access Token Test " + jwt.GenerateJwtAccessToken(jwtPayloadProjection.email()));
    }

}
