package com.skillswap.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "app.jwt")
public class JwtProperties {

    /**
     * HS256 secret — must be long enough for the algorithm (256+ bits recommended).
     */
    private String secret;

    private long expirationMs = 86400000L;
}
