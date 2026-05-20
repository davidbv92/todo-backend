package com.todoapp.backend.controller;

import com.todoapp.backend.dto.CreateTaskRequest;
import com.todoapp.backend.dto.TaskDTO;
import com.todoapp.backend.service.TaskService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Tag(name = "Tareas", description = "CRUD de tareas y búsquedas por campos")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @Operation(summary = "Listar todas las tareas", description = "Devuelve todas las tareas del sistema")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping
    public List<TaskDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    @Operation(summary = "Obtener tarea por ID", description = "Devuelve una tarea específica por su ID")
    @GetMapping("/{id}")
    public TaskDTO getTaskById(
            @Parameter(description = "ID de la tarea") @PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @Operation(summary = "Crear tarea", description = "Crea una nueva tarea asociada al usuario autenticado")
    @PostMapping
    public TaskDTO createTask(
            @Parameter(description = "Datos de la nueva tarea") @RequestBody CreateTaskRequest dto) {
        return taskService.createTask(dto);
    }

    @Operation(summary = "Actualizar tarea", description = "Modifica todos los campos de una tarea existente incluyendo tags y categoría")
    @PutMapping("/{id}")
    public TaskDTO updateTask(
            @Parameter(description = "ID de la tarea") @PathVariable Long id,
            @Parameter(description = "Nuevos datos de la tarea") @RequestBody CreateTaskRequest dto) {
        return taskService.updateTask(id, dto);
    }

    @Operation(summary = "Eliminar tarea", description = "Elimina una tarea por su ID")
    @DeleteMapping("/{id}")
    public void deleteTask(
            @Parameter(description = "ID de la tarea") @PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @Operation(summary = "Filtrar por estado", description = "Devuelve tareas filtradas por estado: PENDING, IN_PROGRESS, DONE")
    @GetMapping("/status")
    public List<TaskDTO> getByStatus(
            @Parameter(description = "Estado de la tarea") @RequestParam String status) {
        return taskService.getByStatus(status);
    }

    @Operation(summary = "Filtrar por prioridad", description = "Devuelve tareas filtradas por prioridad: LOW, MEDIUM, HIGH")
    @GetMapping("/priority")
    public List<TaskDTO> getByPriority(
            @Parameter(description = "Prioridad de la tarea") @RequestParam String priority) {
        return taskService.getByPriority(priority);
    }

    @Operation(summary = "Filtrar por categoría", description = "Devuelve tareas de una categoría específica")
    @GetMapping("/category/{categoryId}")
    public List<TaskDTO> getByCategory(
            @Parameter(description = "ID de la categoría") @PathVariable Long categoryId) {
        return taskService.getByCategory(categoryId);
    }

    @Operation(summary = "Listar tareas destacadas", description = "Devuelve todas las tareas marcadas como destacadas")
    @GetMapping("/featured")
    public List<TaskDTO> getFeatured() {
        return taskService.getFeatured();
    }

    @Operation(summary = "Buscar por título", description = "Devuelve tareas cuyo título contenga el texto indicado")
    @GetMapping("/search")
    public List<TaskDTO> searchByTitle(
            @Parameter(description = "Texto a buscar en el título") @RequestParam String title) {
        return taskService.searchByTitle(title);
    }

    @Operation(summary = "Mis tareas", description = "Devuelve solo las tareas del usuario autenticado")
    @GetMapping("/my")
    public List<TaskDTO> getMyTasks() {
        return taskService.getMyTasks();
    }

    @Operation(summary = "Filtrar por rango de fechas", description = "Devuelve tareas creadas entre dos fechas")
    @GetMapping("/date-range")
    public List<TaskDTO> getByDateRange(
            @Parameter(description = "Fecha inicio (ISO 8601)") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @Parameter(description = "Fecha fin (ISO 8601)") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return taskService.getByDateRange(from, to);
    }

    @Operation(summary = "Mis tareas por rango de fechas", description = "Devuelve las tareas del usuario autenticado creadas entre dos fechas")
    @GetMapping("/my/date-range")
    public List<TaskDTO> getMyTasksByDateRange(
            @Parameter(description = "Fecha inicio (ISO 8601)") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @Parameter(description = "Fecha fin (ISO 8601)") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return taskService.getMyTasksByDateRange(from, to);
    }

    @Operation(summary = "Buscar tareas por tags (cualquiera)", description = "Devuelve tareas que tengan al menos uno de los tags indicados")
    @GetMapping("/by-tags")
    public List<TaskDTO> getByAnyTag(
            @Parameter(description = "Lista de IDs de tags") @RequestParam List<Long> tagIds) {
        return taskService.getTasksByAnyTag(tagIds);
    }

    @Operation(summary = "Mis tareas por tags (cualquiera)", description = "Devuelve las tareas del usuario autenticado con al menos uno de los tags indicados")
    @GetMapping("/my/by-tags")
    public List<TaskDTO> getMyTasksByAnyTag(
            @Parameter(description = "Lista de IDs de tags") @RequestParam List<Long> tagIds) {
        return taskService.getMyTasksByAnyTag(tagIds);
    }
}