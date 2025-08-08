package com.pymes.codigo.chorillanos_app.config.jwtconfig;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.jsonwebtoken.security.Keys;

@Configuration
public class JwtConfig {

    @Value("${jwt.secret:tu_clave_secreta_super_segura_de_32_bytes_minimo}")
    private String jwtSecret;

    @Value("${jwt.expiration:3600000}") // valor por defecto: 1 hora en milisegundos
    private long jwtExpirationMs;

    @Bean
    public SecretKey jwtSecretKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    @Bean
    public long jwtExpirationMs() {
        return jwtExpirationMs;
    }
}