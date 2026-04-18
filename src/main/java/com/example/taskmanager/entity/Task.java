package com.example.taskmanager.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Task {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @Size(min = 3, max = 100, message = "Description 3-100 chars")
    private String description;

    private boolean completed;

    private String fileName;

    @ManyToOne
    private User user;
}