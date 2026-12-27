
package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Поиск задач по пользователю
    List<Task> findAllByUser_Id(Long userId);

    // Поиск задач по категории
    List<Task> findAllByCategory_Id(Long categoryId);

    // Поиск задач по названию категории
    List<Task> findAllByCategory_NameIgnoreCase(String categoryName);

    // Поиск задач пользователя в определённой категории
    List<Task> findAllByUser_IdAndCategory_Id(Long userId, Long categoryId);
}
