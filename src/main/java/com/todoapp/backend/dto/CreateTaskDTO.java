package com.todoapp.backend.dto;

import com.todoapp.backend.entity.enums.TaskPriority;
import com.todoapp.backend.entity.enums.TaskStatus;

import lombok.*;

import java.util.Set;

/**
 * DTO de entrada alternativo para la creación de tareas desde contextos administrativos.
 * Permite especificar el authorId explícitamente, a diferencia de CreateTaskRequest
 * que lo obtiene automáticamente del usuario autenticado mediante SecurityContextHolder.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTaskDTO {

    private String title;

    private String description;

    private Long authorId;

    private Long categoryId;

    private Set<Long> tagIds;

    private boolean featured;

    private TaskStatus status;

    private TaskPriority priority;
}
