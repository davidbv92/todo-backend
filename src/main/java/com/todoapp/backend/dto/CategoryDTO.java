package com.todoapp.backend.dto;

import lombok.*;

/**
 * DTO de salida para la entidad Category.
 * Incluye el campo taskCount calculado dinámicamente para informar
 * al cliente sobre el número de tareas asociadas a cada categoría,
 * dato que no forma parte de la entidad pero es necesario en la vista.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDTO {

    private Long id;

    private String title;

    private Long taskCount;
}
