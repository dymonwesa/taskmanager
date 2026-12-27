
package com.example.taskmanager.service;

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

    // Создать задачу
    @Transactional
    public Task createTask(Task task) {

        // Проверяем существование пользователя
        Long userId = task.getUser().getId();

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found: " + userId));

        // Проверяем существование категории
        Long categoryId = task.getCategory().getId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Category not found: " + categoryId));

        // Устанавливаем найденные объекты
        task.setUser(user);
        task.setCategory(category);

        // Сохраняем задачу
        return taskRepository.save(task);
    }

    // Получить все задачи
    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Получить задачу по ID
    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found: " + id));
    }

    // Обновить задачу
    @Transactional
    public Task updateTask(Long id, Task updatedTask) {

        Task task = getTaskById(id);

        // Проверяем пользователя
        Long userId = updatedTask.getUser().getId();

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found: " + userId));

        // Проверяем категорию
        Long categoryId = updatedTask.getCategory().getId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Category not found: " + categoryId));

        // Обновляем поля задачи
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setCompleted(updatedTask.getCompleted());
        task.setUser(user);
        task.setCategory(category);

        return taskRepository.save(task);
    }

    // Удалить задачу
    @Transactional
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    // Получить задачи конкретного пользователя
    @Transactional(readOnly = true)
    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findAllByUser_Id(userId);
    }

    // Получить задачи по ID категории
    @Transactional(readOnly = true)
    public List<Task> getTasksByCategory(Long categoryId) {
        return taskRepository.findAllByCategory_Id(categoryId);
    }

    // Получить задачи по названию категории
    @Transactional(readOnly = true)
    public List<Task> getTasksByCategoryName(String categoryName) {
        return taskRepository.findAllByCategory_NameIgnoreCase(categoryName);
    }

    // Получить задачи пользователя в конкретной категории
    @Transactional(readOnly = true)
    public List<Task> getTasksByUserAndCategory(Long userId, Long categoryId) {
        return taskRepository.findAllByUser_IdAndCategory_Id(userId, categoryId);
    }
}
