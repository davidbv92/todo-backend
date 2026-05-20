package com.todoapp.backend.service;

import com.todoapp.backend.dto.CreateTaskRequest;
import com.todoapp.backend.dto.TaskDTO;
import com.todoapp.backend.entity.Task;
import com.todoapp.backend.entity.User;
import com.todoapp.backend.entity.Category;
import com.todoapp.backend.entity.enums.TaskPriority;
import com.todoapp.backend.entity.enums.TaskStatus;
import com.todoapp.backend.mapper.TaskMapper;
import com.todoapp.backend.repository.TaskRepository;
import com.todoapp.backend.repository.UserRepository;
import com.todoapp.backend.repository.CategoryRepository;
import com.todoapp.backend.repository.TagRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class TaskService {

    private final TagRepository tagRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public TaskService(
        TaskRepository taskRepository,
        UserRepository userRepository,
        CategoryRepository categoryRepository,
        TagRepository tagRepository
) {
    this.taskRepository = taskRepository;
    this.userRepository = userRepository;
    this.categoryRepository = categoryRepository;
    this.tagRepository = tagRepository;
}

    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TaskDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return TaskMapper.toDTO(task);
    }

    public TaskDTO createTask(CreateTaskRequest dto) {

        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setFeatured(dto.isFeatured());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setCreatedAt(LocalDateTime.now());
        
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setAuthor(user);

        
        task.setCategory(
                categoryRepository.findById(dto.getCategoryId()).orElse(null)
        );

        task.setTags(
                new HashSet<>(tagRepository.findAllById(dto.getTagIds()))
        );

        Task saved = taskRepository.save(task);

        return TaskMapper.toDTO(saved);
    }

    

    public TaskDTO updateTask(Long id, CreateTaskRequest dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isAdminOrManager = currentUser.getRole().name().equals("ADMIN") 
                || currentUser.getRole().name().equals("MANAGER");

        if (!isAdminOrManager && !task.getAuthor().getUsername().equals(username)) {
        throw new RuntimeException("No autorizado: la tarea no pertenece al usuario autenticado");
        }

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setFeatured(dto.isFeatured());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());

        task.setCategory(
                dto.getCategoryId() != null
                ? categoryRepository.findById(dto.getCategoryId()).orElse(null)
                : null
        );

        task.setTags(
                dto.getTagIds() != null
                ? new HashSet<>(tagRepository.findAllById(dto.getTagIds()))
                : new HashSet<>()
        );

        return TaskMapper.toDTO(taskRepository.save(task));
        }

        public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isAdminOrManager = currentUser.getRole().name().equals("ADMIN") 
                || currentUser.getRole().name().equals("MANAGER");

        if (!isAdminOrManager && !task.getAuthor().getUsername().equals(username)) {
        throw new RuntimeException("No autorizado: la tarea no pertenece al usuario autenticado");
        }

        taskRepository.deleteById(id);
        }

    public List<TaskDTO> getByStatus(String status) {
        return taskRepository.findByStatus(TaskStatus.valueOf(status))
                .stream().map(TaskMapper::toDTO).toList();
    }

    public List<TaskDTO> getByPriority(String priority) {
        return taskRepository.findByPriority(TaskPriority.valueOf(priority))
                .stream().map(TaskMapper::toDTO).toList();
    }

    public List<TaskDTO> getByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow();

        return taskRepository.findByCategory(category)
                .stream().map(TaskMapper::toDTO).toList();
    }

    public List<TaskDTO> getFeatured() {
        return taskRepository.findByFeatured(true)
                .stream().map(TaskMapper::toDTO).toList();
    }

    public List<TaskDTO> searchByTitle(String title) {
        return taskRepository.findByTitleContainingIgnoreCase(title)
                .stream().map(TaskMapper::toDTO).toList();
    }

    public List<TaskDTO> getMyTasks() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return taskRepository.findByAuthor(user)
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }


    public List<TaskDTO> getByDateRange(LocalDateTime from, LocalDateTime to) {
    return taskRepository.findByCreatedAtBetween(from, to)
            .stream().map(TaskMapper::toDTO).toList();
}

    public List<TaskDTO> getMyTasksByDateRange(LocalDateTime from, LocalDateTime to) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return taskRepository.findByAuthorAndCreatedAtBetween(user, from, to)
                .stream().map(TaskMapper::toDTO).toList();
    }

    public List<TaskDTO> getTasksByAnyTag(List<Long> tagIds) {
        return taskRepository.findByAnyTag(tagIds)
                .stream().map(TaskMapper::toDTO).toList();
    }

    public List<TaskDTO> getMyTasksByAnyTag(List<Long> tagIds) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return taskRepository.findByAnyTagAndAuthor(tagIds, user)
                .stream().map(TaskMapper::toDTO).toList();
    }
}