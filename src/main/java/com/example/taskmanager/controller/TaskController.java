package com.example.taskmanager.controller;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // LIST PAGE
    @GetMapping
    public String list(Model model) {
        model.addAttribute("tasks", service.getAll());
        return "tasks";
    }

    // ADD PAGE
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("task", new Task());
        return "add-task";
    }

    // SAVE
    @PostMapping("/add")
    public String save(@Valid @ModelAttribute Task task,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file) throws IOException {

        if (result.hasErrors()) {
            return "add-task";
        }

        if (!file.isEmpty()) {
            task.setFileName(file.getOriginalFilename());
        }

        service.save(task);
        return "redirect:/tasks";
    }
}