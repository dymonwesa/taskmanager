package com.example.taskmanager.controller;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Создание задачи
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @RequestBody TaskRequest request
    ) {
        TaskResponse response = taskService.createTask(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Получение всех задач
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {

        return ResponseEntity.ok(taskService.getAllTasks());
    }

    // Получение задачи по ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    // Обновление задачи
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @RequestBody TaskRequest request
    ) {
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    // Удаление задачи
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id
    ) {
        taskService.deleteTask(id);

        return ResponseEntity.noContent().build();
    }

    // Получение задач конкретного пользователя
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskResponse>> getTasksByUser(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                taskService.getTasksByUser(userId)
        );
    }

    // Получение задач по ID категории
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<TaskResponse>> getTasksByCategory(
            @PathVariable Long categoryId
    ) {
        return ResponseEntity.ok(
                taskService.getTasksByCategory(categoryId)
        );
    }

    // Получение задач по названию категории
    @GetMapping("/category/name/{categoryName}")
    public ResponseEntity<List<TaskResponse>> getTasksByCategoryName(
            @PathVariable String categoryName
    ) {
        return ResponseEntity.ok(
                taskService.getTasksByCategoryName(categoryName)
        );
    }

    // Получение задач пользователя в определённой категории
    @GetMapping("/user/{userId}/category/{categoryId}")
    public ResponseEntity<List<TaskResponse>> getTasksByUserAndCategory(
            @PathVariable Long userId,
            @PathVariable Long categoryId
    ) {
        return ResponseEntity.ok(
                taskService.getTasksByUserAndCategory(userId, categoryId)
        );
    }
}