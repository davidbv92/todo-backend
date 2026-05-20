package com.todoapp.backend.controller;

import com.todoapp.backend.dto.UserDTO;
import com.todoapp.backend.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Usuarios", description = "Gestión de usuarios, roles y perfil")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Listar usuarios", description = "Devuelve todos los usuarios registrados")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @Operation(summary = "Crear usuario", description = "Crea un nuevo usuario")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping
    public UserDTO createUser(
            @Parameter(description = "Datos del usuario") @RequestBody UserDTO dto) {
        return userService.createUser(dto);
    }

    @Operation(summary = "Actualizar usuario", description = "Modifica los datos de un usuario")
    @PutMapping("/{id}")
    public UserDTO updateUser(
            @Parameter(description = "ID del usuario") @PathVariable Long id,
            @Parameter(description = "Nuevos datos") @RequestBody UserDTO dto) {
        return userService.updateUser(id, dto);
    }

    @Operation(summary = "Eliminar usuario", description = "Elimina un usuario y todos sus datos asociados")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteUser(
            @Parameter(description = "ID del usuario") @PathVariable Long id) {
        userService.deleteUser(id);
    }

    @Operation(summary = "Promocionar a Gestor", description = "Cambia el rol del usuario a MANAGER. Solo ADMIN")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/{id}/promote")
    public UserDTO promoteToManager(
            @Parameter(description = "ID del usuario") @PathVariable Long id) {
        return userService.promoteToManager(id);
    }

    @Operation(summary = "Degradar a Usuario", description = "Cambia el rol del usuario a USER. Solo ADMIN")
    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/{id}/demote")
    public UserDTO demoteToUser(
            @Parameter(description = "ID del usuario") @PathVariable Long id) {
        return userService.demoteToUser(id);
    }

    @Operation(summary = "Ver perfil", description = "Devuelve el perfil de un usuario por ID")
    @GetMapping("/{id}/profile")
    public UserDTO getProfile(
            @Parameter(description = "ID del usuario") @PathVariable Long id) {
        return userService.getProfile(id);
    }

    @Operation(summary = "Actualizar perfil", description = "Modifica el nombre y email del usuario")
    @PutMapping("/{id}/profile")
    public UserDTO updateProfile(
            @Parameter(description = "ID del usuario") @PathVariable Long id,
            @Parameter(description = "Datos del perfil") @RequestBody UserDTO dto) {
        return userService.updateProfile(id, dto);
    }

    @Operation(summary = "Mi perfil", description = "Devuelve los datos del usuario autenticado")
    @GetMapping("/me")
    public UserDTO getMe(Authentication authentication) {
        return userService.getByUsername(authentication.getName());
    }
}