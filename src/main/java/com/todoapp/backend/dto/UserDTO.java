package com.todoapp.backend.dto;

import com.todoapp.backend.entity.enums.UserRole;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de salida para la entidad User.
 * Expone los datos del usuario sin incluir la contraseña,
 * garantizando que información sensible no sea accesible a través de la API.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {

    private Long id;
    private String username;
    private String email;
    private String fullname;
    private UserRole role;
}
