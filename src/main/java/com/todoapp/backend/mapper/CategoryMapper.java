package com.todoapp.backend.mapper;

import com.todoapp.backend.dto.CategoryDTO;
import com.todoapp.backend.entity.Category;

public class CategoryMapper {

    public static CategoryDTO toDTO(Category category) {

        if (category == null) {
            return null;
        }

        return CategoryDTO.builder()
                .id(category.getId())
                .title(category.getTitle())
                .build();
    }
}
