package com.example.taskmanager;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskmanagerApplicationTests {
	@Mock
	private TaskRepository taskRepository;

	@InjectMocks
	private TaskService taskService;

	@Test
	void shouldReturnAllTasks() {

		Task task = new Task();
		task.setTitle("Java Homework");

		when(taskRepository.findAll())
				.thenReturn(List.of(task));

		List<Task> result = taskService.getAll();

		assertEquals(1, result.size());
		assertEquals("Java Homework", result.get(0).getTitle());

		verify(taskRepository).findAll();
	}

	@Test
	void shouldSaveTask() {

		Task task = new Task();
		task.setTitle("Spring Boot");

		taskService.save(task);

		verify(taskRepository, times(1))
				.save(task);
	}

	@Test
	void shouldReturnEmptyTaskList() {

		when(taskRepository.findAll())
				.thenReturn(List.of());

		List<Task> result = taskService.getAll();

		assertTrue(result.isEmpty());

		verify(taskRepository).findAll();
	}
}
