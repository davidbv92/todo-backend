package com.todoapp.backend.controller;

import com.todoapp.backend.dto.CategoryDTO;
import com.todoapp.backend.service.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Categorías", description = "Gestión de categorías de tareas")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Operation(summary = "Listar categorías", description = "Devuelve todas las categorías disponibles")
    @GetMapping
    public List<CategoryDTO> getAll() {
        return categoryService.getAll();
    }

    @Operation(summary = "Obtener categoría por ID", description = "Devuelve una categoría específica por su ID")
    @GetMapping("/{id}")
    public CategoryDTO getById(
            @Parameter(description = "ID de la categoría") @PathVariable Long id) {
        return categoryService.getById(id);
    }

    @Operation(summary = "Crear categoría", description = "Crea una nueva categoría. Solo ADMIN y MANAGER")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping
    public CategoryDTO create(
            @Parameter(description = "Datos de la categoría") @RequestBody CategoryDTO dto) {
        return categoryService.create(dto);
    }

    @Operation(summary = "Actualizar categoría", description = "Modifica una categoría existente. Solo ADMIN y MANAGER")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PutMapping("/{id}")
    public CategoryDTO update(
            @Parameter(description = "ID de la categoría") @PathVariable Long id,
            @Parameter(description = "Nuevos datos de la categoría") @RequestBody CategoryDTO dto) {
        return categoryService.update(id, dto);
    }

    @Operation(summary = "Eliminar categoría", description = "Elimina una categoría. Solo ADMIN y MANAGER")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @DeleteMapping("/{id}")
    public void delete(
            @Parameter(description = "ID de la categoría") @PathVariable Long id) {
        categoryService.delete(id);
    }
}