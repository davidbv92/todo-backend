package com.todoapp.backend.mapper;

import com.todoapp.backend.dto.TaskDTO;
import com.todoapp.backend.entity.Task;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.stream.Collectors;

public class TaskMapper {

    public static TaskDTO toDTO(Task task) {

        if (task == null) {
            return null;
        }

        return TaskDTO.builder()
                .id(task.getId())
                .createdAt(task.getCreatedAt())
                .title(task.getTitle())
                .description(task.getDescription())
                .featured(task.isFeatured())
                .status(task.getStatus())
                .priority(task.getPriority())

                .author(UserMapper.toDTO(task.getAuthor()))

                .category(CategoryMapper.toDTO(task.getCategory()))

                .tags(
                    task.getTags() != null
                        ? task.getTags()
                            .stream()
                            .map(TagMapper::toDTO)
                            .collect(Collectors.toSet())
                        : new HashSet<>()
                )

                .build();
    }


    public static Task fromDTO(TaskDTO dto) {

        if (dto == null) return null;

        Task task = new Task();

        task.setId(dto.getId());
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setFeatured(dto.isFeatured());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setCreatedAt(LocalDateTime.now());

        task.setAuthor(null);
        task.setCategory(null);
        task.setTags(Collections.emptySet());

        return task;
    }
}
