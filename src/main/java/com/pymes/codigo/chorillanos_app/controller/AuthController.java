package com.pymes.codigo.chorillanos_app.controller;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pymes.codigo.chorillanos_app.model.entity.Usuario;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200", originPatterns = "*")
@RestController
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private SecretKey jwtSecretKey;

    @Autowired
    private long jwtExpirationMs; // <-- Inyecta la expiración

    /**
     * Endpoint para login de usuario. Devuelve un JWT si la autenticación es
     * exitosa.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid Usuario user) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

            User principal = (User) authentication.getPrincipal();
            Collection<? extends GrantedAuthority> roles = principal.getAuthorities();

            Claims claims = Jwts.claims()
                    .add("authorities", new ObjectMapper().writeValueAsString(roles))
                    .add("username", principal.getUsername())
                    .build();

            String token = Jwts.builder()
                    .subject(principal.getUsername())
                    .claims(claims)
                    .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs)) // <--- Usar valor centralizado
                    .issuedAt(new Date())
                    .signWith(jwtSecretKey)
                    .compact();

            Map<String, String> body = new HashMap<>();
            body.put("token", token);
            body.put("username", principal.getUsername());
            body.put("message", String.format("Hola %s has iniciado sesión con éxito!", principal.getUsername()));

            return ResponseEntity.ok(body);

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuario o contraseña incorrectos");
            return ResponseEntity.status(401).body(error);
        }
    }

    /**
     * Endpoint para logout. En JWT, el logout es responsabilidad del cliente.
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        Map<String, String> body = new HashMap<>();
        body.put("message", "Sesión cerrada correctamente");
        return ResponseEntity.ok(body);
    }
}
