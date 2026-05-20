package com.todoapp.backend.dto;

import lombok.*;

/**
 * DTO de entrada para la creación de usuarios desde el panel de administración.
 * Recibe la contraseña en texto plano para que la capa de servicio la hashee con BCrypt
 * antes de persistirla, evitando que la entidad User se exponga directamente en la API.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserDTO {

    private String username;

    private String password;

    private String email;

    private String fullname;
}