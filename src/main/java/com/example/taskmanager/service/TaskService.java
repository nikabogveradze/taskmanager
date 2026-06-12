package com.example.taskmanager.service;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.repository.TaskRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Cacheable("tasks")
    public List<Task> getAll() {
        log.info("Fetching all tasks");
        return taskRepository.findAll();
    }

    @CacheEvict(value = "tasks", allEntries = true)
    @Async
    public void save(Task task) {
        log.info("Saving task and clearing cache");
        taskRepository.save(task);
    }
}
