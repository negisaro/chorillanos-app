package com.pymes.codigo.chorillanos_app.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pymes.codigo.chorillanos_app.model.entity.Usuario;
import com.pymes.codigo.chorillanos_app.model.service.UserService;
import jakarta.validation.Valid;

/**
 * Controlador REST para la gestión de usuarios.
 */
@CrossOrigin(origins = "http://localhost:4200", originPatterns = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * Lista todos los usuarios.
     */
    @GetMapping
    public ResponseEntity<List<Usuario>> list() {
        List<Usuario> users = userService.findAll();
        return ResponseEntity.ok(users);
    }

    /**
     * Lista usuarios de forma paginada.
     */
    @GetMapping("/page/{page}")
    public ResponseEntity<Page<Usuario>> listPageable(@PathVariable Integer page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Usuario> users = userService.findAll(pageable);
        return ResponseEntity.ok(users);
    }

    /**
     * Registro de usuario (rol usuario por defecto).
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody Usuario user, BindingResult result) {
        user.setAdmin(false);
        return create(user, result);
    }

    /**
     * Crea un usuario (requiere rol ADMIN).
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Usuario user, BindingResult result) {
        if (result.hasFieldErrors()) {
            return validation(result);
        }
        Usuario savedUser = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    /**
     * Elimina un usuario por ID.
     */
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Optional<Usuario> userOptional = userService.delete(id);
        if (userOptional.isPresent()) {
            return ResponseEntity.ok(userOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Maneja los errores de validación.
     */
    private ResponseEntity<Map<String, Object>> validation(BindingResult result) {
        List<Map<String, String>> errors = new java.util.ArrayList<>();
        result.getFieldErrors().forEach(err -> {
            Map<String, String> error = new HashMap<>();
            error.put("campo", err.getField());
            error.put("mensaje", err.getDefaultMessage());
            errors.add(error);
        });
        Map<String, Object> response = new HashMap<>();
        response.put("errores", errors);
        response.put("mensaje", "Validación fallida. Corrija los campos e intente nuevamente.");
        return ResponseEntity.badRequest().body(response);
    }
}
