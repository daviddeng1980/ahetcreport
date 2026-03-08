package com.etc.daily.config;

import com.etc.daily.utils.JwtUtil;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {
    private String secret;
    private Long expiration;
    private String header;
    private String tokenPrefix;

    @Bean
    public JwtUtil jwtUtil() {
        return new JwtUtil(secret, expiration, header, tokenPrefix);
    }
}
