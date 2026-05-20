package com.todoapp.backend.dto;

import com.todoapp.backend.entity.enums.TaskPriority;
import com.todoapp.backend.entity.enums.TaskStatus;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * DTO de salida para la entidad Task.
 * Se utiliza para devolver los datos de una tarea en las respuestas de la API,
 * incluyendo las relaciones anidadas (autor, categoría, tags) ya mapeadas.
 * Evita exponer la entidad JPA directamente y permite controlar qué campos se serializan.
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskDTO {

    private Long id;

    private LocalDateTime createdAt;

    private String title;

    private String description;

    private boolean featured;

    private TaskStatus status;

    private TaskPriority priority;

    private UserDTO author;

    private CategoryDTO category;

    private Set<TagDTO> tags;
}
