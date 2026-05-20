package com.todoapp.backend.repository;

import com.todoapp.backend.entity.Tag;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Long> {

    Optional<Tag> findByName(String name);

    boolean existsByName(String name);

    List<Tag> findByUserId(Long userId);

    List<Tag> findByUserUsername(String username);
}
