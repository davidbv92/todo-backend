package com.todoapp.backend.dto;

import lombok.*;

/**
 * DTO de transferencia básica para la entidad Tag.
 * Simplifica la representación del tag en las respuestas de la API,
 * evitando serializar la relación con el usuario propietario.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TagDTO {

    private Long id;

    private String name;
}
