package com.todoapp.backend.service;

import com.todoapp.backend.dto.TaskDTO;
import com.todoapp.backend.dto.TagDTO;
import com.todoapp.backend.entity.Task;
import com.todoapp.backend.entity.User;
import com.todoapp.backend.exception.TagInUseException;
import com.todoapp.backend.entity.Tag;
import com.todoapp.backend.mapper.TaskMapper;
import com.todoapp.backend.mapper.TagMapper;
import com.todoapp.backend.repository.TaskRepository;
import com.todoapp.backend.repository.UserRepository;
import com.todoapp.backend.repository.TagRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TagService {

    private final TagRepository tagRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TagService(TagRepository tagRepository, TaskRepository taskRepository, UserRepository userRepository) {
        this.tagRepository = tagRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }


    public List<TagDTO> getAllTags() {
        return tagRepository.findAll()
                .stream().map(TagMapper::toDTO).toList();
    }

    public TagDTO createTag(TagDTO dto) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Tag tag = new Tag();
        tag.setName(dto.getName());
        tag.setUser(user);

        Tag saved = tagRepository.save(tag);

        return new TagDTO(saved.getId(), saved.getName());
    }

    public void deleteTag(Long tagId, String username) {

        User user = userRepository.findByUsername(username)
            .orElseThrow();

        Tag tag = tagRepository.findById(tagId)
            .orElseThrow();

        if (!tag.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("No autorizado");
        }

        long count = taskRepository.countByTagsId(tagId);

        if (count > 0) {
            throw new TagInUseException(count);
        }

        tagRepository.delete(tag);
    }


    public TaskDTO assignTagToTask(Long taskId, Long tagId) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        Tag tag = tagRepository.findById(tagId).orElseThrow();

        task.getTags().add(tag);

        return TaskMapper.toDTO(taskRepository.save(task));
    }

    public TaskDTO removeTagFromTask(Long taskId, Long tagId) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        Tag tag = tagRepository.findById(tagId).orElseThrow();

        task.getTags().remove(tag);

        return TaskMapper.toDTO(taskRepository.save(task));
    }

    public List<TaskDTO> getTasksByTags(List<Long> tagIds) {
        Set<Tag> tags = tagRepository.findAllById(tagIds).stream().collect(Collectors.toSet());

        return taskRepository.findAll()
                .stream()
                .filter(t -> t.getTags().containsAll(tags))
                .map(TaskMapper::toDTO)
                .toList();
    }


    public Tag updateTag(Long id, String newName, String username) {

        User user = userRepository.findByUsername(username)
            .orElseThrow();

        Tag tag = tagRepository.findById(id)
            .orElseThrow();

            System.out.println("TAG USER: " + tag.getUser().getId());
            System.out.println("REQUEST USER: " + user.getId());

        if (!tag.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("No autorizado");
        }

        tag.setName(newName);

        return tagRepository.save(tag);
    }


    public List<Tag> getTagsByUser(Long userId) {
        return tagRepository.findByUserId(userId);
    }

    public List<Tag> getTagsByUsername(String username) {
        return tagRepository.findByUserUsername(username);
    }
}