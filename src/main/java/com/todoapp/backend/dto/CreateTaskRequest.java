package com.todoapp.backend.dto;

import com.todoapp.backend.entity.enums.TaskPriority;
import com.todoapp.backend.entity.enums.TaskStatus;
import lombok.*;

import java.util.Set;

/**
 * DTO de entrada para la creación y actualización de tareas.
 * Recibe los identificadores de categoría (categoryId) y tags (tagIds)
 * en lugar de los objetos completos, evitando problemas de deserialización
 * de relaciones JPA y desacoplando la capa de presentación del modelo de datos.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTaskRequest {

    private String title;
    private String description;

    private boolean featured;

    private TaskStatus status;
    private TaskPriority priority;

    private Long categoryId;

    private Set<Long> tagIds;
}