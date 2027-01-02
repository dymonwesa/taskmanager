package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.model.Category;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.CategoryRepository;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public TaskService(
            TaskRepository taskRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository
    ) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    // Создание задачи
    @Transactional
    public TaskResponse createTask(TaskRequest request) {

        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User not found: " + request.userId()
                        ));

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Category not found: " + request.categoryId()
                        ));

        Task task = new Task();

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setCompleted(request.completed());
        task.setUser(user);
        task.setCategory(category);

        Task savedTask = taskRepository.save(task);

        return convertToResponse(savedTask);
    }

    // Получение всех задач
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks() {

        return taskRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Получение задачи по ID
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found: " + id));

        return convertToResponse(task);
    }

    // Обновление задачи
    @Transactional
    public TaskResponse updateTask(Long id, TaskRequest request) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found: " + id));

        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User not found: " + request.userId()
                        ));

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Category not found: " + request.categoryId()
                        ));

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setCompleted(request.completed());
        task.setUser(user);
        task.setCategory(category);

        Task updatedTask = taskRepository.save(task);

        return convertToResponse(updatedTask);
    }

    // Удаление задачи
    @Transactional
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found: " + id));

        taskRepository.delete(task);
    }

    // Получение задач пользователя
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByUser(Long userId) {

        return taskRepository.findAllByUser_Id(userId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Получение задач по ID категории
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByCategory(Long categoryId) {

        return taskRepository.findAllByCategory_Id(categoryId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Получение задач по названию категории
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByCategoryName(String categoryName) {

        return taskRepository.findAllByCategory_NameIgnoreCase(categoryName)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Получение задач пользователя в определённой категории
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByUserAndCategory(
            Long userId,
            Long categoryId
    ) {

        return taskRepository.findAllByUser_IdAndCategory_Id(userId, categoryId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Преобразование Entity в Response DTO
    private TaskResponse convertToResponse(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getCompleted(),
                task.getCreatedAt(),
                task.getUser().getId(),
                task.getCategory().getId()
        );
    }
}