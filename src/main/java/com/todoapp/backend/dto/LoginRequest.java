package com.todoapp.backend.dto;

import lombok.*;

/**
 * DTO de entrada específico para el endpoint de login.
 * Limita los campos visibles en Swagger a username y password,
 * evitando que se muestre la entidad User completa en la documentación.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    private String username;
    private String password;
}