package com.todoapp.backend.service;

import com.todoapp.backend.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final TaskRepository taskRepository;

    public DashboardService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Map<String, Object> getSummary() {

        Map<String, Object> map = new HashMap<>();

        map.put("totalTasks", taskRepository.count());
        map.put("completed", taskRepository.findByStatus(null).size()); // simplificado
        map.put("featured", taskRepository.findByFeatured(true).size());

        return map;
    }
}