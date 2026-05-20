package com.todoapp.backend.controller;

import com.todoapp.backend.dto.LoginRequest;
import com.todoapp.backend.entity.User;
import com.todoapp.backend.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Autenticación", description = "Endpoints de login y registro")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Iniciar sesión", description = "Autentica al usuario y devuelve un token JWT")
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Parameter(description = "Credenciales del usuario") @RequestBody LoginRequest login) {
        try {
            String token = userService.login(login.getUsername(), login.getPassword());
            return ResponseEntity.ok(token);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @Operation(summary = "Registrar usuario", description = "Crea un nuevo usuario con rol USER")
    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Parameter(description = "Datos del nuevo usuario") @RequestBody User user) {
        return ResponseEntity.ok(userService.register(user));
    }
}