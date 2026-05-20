package com.todoapp.backend.controller;

import com.todoapp.backend.dto.TagDTO;
import com.todoapp.backend.dto.TaskDTO;
import com.todoapp.backend.entity.Tag;
import com.todoapp.backend.service.TagService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@io.swagger.v3.oas.annotations.tags.Tag(name = "Tags", description = "Gestión de tags y asignación a tareas")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/tags")
@CrossOrigin(origins = "*")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @Operation(summary = "Listar mis tags", description = "Devuelve los tags del usuario autenticado")
    @GetMapping
    public List<Tag> getTags(Authentication authentication) {
        return tagService.getTagsByUsername(authentication.getName());
    }

    @Operation(summary = "Crear tag", description = "Crea un nuevo tag asociado al usuario autenticado")
    @PostMapping
    public TagDTO createTag(
            @Parameter(description = "Datos del tag") @RequestBody TagDTO dto) {
        return tagService.createTag(dto);
    }

    @Operation(summary = "Actualizar tag", description = "Modifica el nombre de un tag existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTag(
            @Parameter(description = "ID del tag") @PathVariable Long id,
            @Parameter(description = "Nuevo nombre del tag") @RequestBody Map<String, String> body,
            @AuthenticationPrincipal UserDetails userDetails) {

        Tag updated = tagService.updateTag(id, body.get("name"), userDetails.getUsername());
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Eliminar tag", description = "Elimina un tag. Falla si está en uso a menos que se use /force")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTag(
            @Parameter(description = "ID del tag") @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        tagService.deleteTag(id, userDetails.getUsername());
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Asignar tag a tarea", description = "Asocia un tag existente a una tarea")
    @PostMapping("/assign")
    public TaskDTO assignTagToTask(
            @Parameter(description = "ID de la tarea") @RequestParam Long taskId,
            @Parameter(description = "ID del tag") @RequestParam Long tagId) {
        return tagService.assignTagToTask(taskId, tagId);
    }

    @Operation(summary = "Quitar tag de tarea", description = "Elimina la asociación entre un tag y una tarea")
    @DeleteMapping("/remove")
    public TaskDTO removeTagFromTask(
            @Parameter(description = "ID de la tarea") @RequestParam Long taskId,
            @Parameter(description = "ID del tag") @RequestParam Long tagId) {
        return tagService.removeTagFromTask(taskId, tagId);
    }

    @Operation(summary = "Buscar tareas por tags", description = "Devuelve tareas que contengan TODOS los tags indicados")
    @GetMapping("/tasks")
    public List<TaskDTO> getTasksByTags(
            @Parameter(description = "Lista de IDs de tags") @RequestParam List<Long> tagIds) {
        return tagService.getTasksByTags(tagIds);
    }
}