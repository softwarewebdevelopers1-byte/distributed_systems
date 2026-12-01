package com.Distro.sys.security.PasswordHashing;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BcryptPass {
    public BcryptPass() {
    }

    @Bean("PassBcrypt")
    public PasswordEncoder passwordEncoderByBcrypt() {
        return new BCryptPasswordEncoder();
    }

}
