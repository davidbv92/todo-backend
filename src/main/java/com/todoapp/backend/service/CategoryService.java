package com.todoapp.backend.service;

import com.todoapp.backend.dto.CategoryDTO;
import com.todoapp.backend.entity.Category;
import com.todoapp.backend.mapper.CategoryMapper;
import com.todoapp.backend.repository.CategoryRepository;
import com.todoapp.backend.repository.TaskRepository;

import org.springframework.core.task.TaskRejectedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final TaskRepository taskRepository;

    public CategoryService(CategoryRepository categoryRepository, TaskRepository taskRepository) {
        this.categoryRepository = categoryRepository;
        this.taskRepository = taskRepository;
    }

    public List<CategoryDTO> getAll() {

        return categoryRepository.findAll()
            .stream()
            .map(cat -> new CategoryDTO(
                cat.getId(),
                cat.getTitle(),
                taskRepository.countByCategoryId(cat.getId())
            ))
            .toList();
    }

    public CategoryDTO getById(Long id) {
        return CategoryMapper.toDTO(categoryRepository.findById(id).orElseThrow());
    }

    public CategoryDTO create(CategoryDTO dto) {
        Category c = new Category();
        c.setTitle(dto.getTitle());
        return CategoryMapper.toDTO(categoryRepository.save(c));
    }

    public CategoryDTO update(Long id, CategoryDTO dto) {
        Category c = categoryRepository.findById(id).orElseThrow();
        c.setTitle(dto.getTitle());
        return CategoryMapper.toDTO(categoryRepository.save(c));
    }

    public void delete(Long id) {

        if (taskRepository.existsByCategoryId(id)) {
            throw new RuntimeException("No puedes borrar una categoría con tareas asociadas");
        }

        categoryRepository.deleteById(id);
    }
}