package com.todoapp.backend.mapper;

import com.todoapp.backend.dto.TagDTO;
import com.todoapp.backend.entity.Tag;

public class TagMapper {

    public static TagDTO toDTO(Tag tag) {

        if (tag == null) {
            return null;
        }

        return TagDTO.builder()
                .id(tag.getId())
                .name(tag.getName())
                .build();
    }
}
