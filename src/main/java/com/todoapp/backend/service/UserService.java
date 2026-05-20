package com.todoapp.backend.service;

import com.todoapp.backend.dto.UserDTO;
import com.todoapp.backend.entity.Tag;
import com.todoapp.backend.entity.Task;
import com.todoapp.backend.entity.User;
import com.todoapp.backend.entity.enums.UserRole;
import com.todoapp.backend.mapper.UserMapper;
import com.todoapp.backend.repository.TagRepository;
import com.todoapp.backend.repository.TaskRepository;
import com.todoapp.backend.repository.UserRepository;
import com.todoapp.backend.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TagRepository tagRepository;     
    private final TaskRepository taskRepository;   
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, TagRepository tagRepository,
                   TaskRepository taskRepository, PasswordEncoder passwordEncoder,
                   JwtService jwtService) {
    this.userRepository = userRepository;
    this.tagRepository = tagRepository;
    this.taskRepository = taskRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
}

    public String login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(user.getUsername(), user.getRole().name());
    }

    public String register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(UserRole.USER);
        userRepository.save(user);
        return "User created";
    }
    

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream().map(UserMapper::toDTO).toList();
    }

    public UserDTO createUser(UserDTO dto) {
        User u = new User();
        u.setUsername(dto.getUsername());
        u.setEmail(dto.getEmail());
        u.setFullname(dto.getFullname());
        u.setRole(dto.getRole());

        return UserMapper.toDTO(userRepository.save(u));
    }

    public UserDTO updateUser(Long id, UserDTO dto) {
        User u = userRepository.findById(id).orElseThrow();
        u.setUsername(dto.getUsername());
        u.setEmail(dto.getEmail());
        u.setFullname(dto.getFullname());

        return UserMapper.toDTO(userRepository.save(u));
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        
        List<Tag> userTags = tagRepository.findByUserId(id);

        
        if (!userTags.isEmpty()) {
            List<Task> tasksWithTags = taskRepository.findAll().stream()
                    .filter(t -> t.getTags().stream()
                            .anyMatch(userTags::contains))
                    .collect(Collectors.toList());

            for (Task task : tasksWithTags) {
                task.getTags().removeAll(userTags);
                taskRepository.save(task);
            }
        }

        
        tagRepository.deleteAll(userTags);

        
        taskRepository.deleteAll(taskRepository.findByAuthor(user));

        
        userRepository.deleteById(id);
    }

    

    public UserDTO promoteToManager(Long id) {
        User u = userRepository.findById(id).orElseThrow();
        u.setRole(UserRole.MANAGER);
        return UserMapper.toDTO(userRepository.save(u));
    }

    public UserDTO demoteToUser(Long id) {
        User u = userRepository.findById(id).orElseThrow();
        u.setRole(UserRole.USER);
        return UserMapper.toDTO(userRepository.save(u));
    }

    

    public UserDTO getProfile(Long id) {
        return UserMapper.toDTO(userRepository.findById(id).orElseThrow());
    }

    public UserDTO updateProfile(Long id, UserDTO dto) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (dto.getFullname() != null) u.setFullname(dto.getFullname());
        if (dto.getEmail() != null)    u.setEmail(dto.getEmail());

        return UserMapper.toDTO(userRepository.save(u));
    }


    public UserDTO getByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return UserMapper.toDTO(user);
    }
    
}