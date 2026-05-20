package com.todoapp.backend.repository;

import com.todoapp.backend.entity.Task;
import com.todoapp.backend.entity.User;
import com.todoapp.backend.entity.Category;
import com.todoapp.backend.entity.enums.TaskPriority;
import com.todoapp.backend.entity.enums.TaskStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByAuthor(User author);

    List<Task> findByCategory(Category category);

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    List<Task> findByFeatured(boolean featured);

    List<Task> findByTitleContainingIgnoreCase(String title);

    boolean existsByCategoryId(Long id);

    long countByCategoryId(Long categoryId);

    long countByTagsId(Long tagId);

    List<Task> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);
    List<Task> findByAuthorAndCreatedAtBetween(User author, LocalDateTime from, LocalDateTime to);

    @Query("SELECT DISTINCT t FROM Task t JOIN t.tags tag WHERE tag.id IN :tagIds")
    List<Task> findByAnyTag(@Param("tagIds") List<Long> tagIds);

    @Query("SELECT DISTINCT t FROM Task t JOIN t.tags tag WHERE tag.id IN :tagIds AND t.author = :author")
    List<Task> findByAnyTagAndAuthor(@Param("tagIds") List<Long> tagIds, @Param("author") User author);


    // @Query("SELECT COUNT(t) FROM Task t WHERE t.category.id = :categoryId")
    // long countByCategoryId(@Param("categoryId") Long categoryId);
}
