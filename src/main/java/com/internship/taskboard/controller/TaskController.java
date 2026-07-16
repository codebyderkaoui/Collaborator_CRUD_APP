package com.internship.taskboard.controller;

import com.internship.taskboard.model.Task;
import com.internship.taskboard.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @Valid @RequestBody Task updatedTask) {
        return taskService.updateTask(id, updatedTask);
    }

    @PostMapping
    public Task createTask(@Valid @RequestBody Task task, @RequestParam Long boardId) {
        return taskService.createTask(task, boardId);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTaskById(id);
    }

    @PutMapping("/{taskId}/assign/{userId}")
    public Task assignTaskToUser(@PathVariable Long taskId, @PathVariable Long userId) {
        return taskService.assignUserToTask(taskId, userId);
    }

    @PutMapping("/{taskId}/unassign/{userId}")
    public Task unassignTaskFromUser(@PathVariable Long taskId, @PathVariable Long userId) {
        return taskService.unassignUserFromTask(taskId, userId);
    }
}