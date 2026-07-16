package com.internship.taskboard.service;

import com.internship.taskboard.model.Task;
import com.internship.taskboard.repository.TaskRepository;
import com.internship.taskboard.model.Board;
import com.internship.taskboard.repository.BoardRepository;
import com.internship.taskboard.model.User;
import com.internship.taskboard.repository.UserRepository;

import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final BoardRepository boardRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, BoardRepository boardRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.boardRepository = boardRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public List<Task> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        tasks.forEach(t -> t.getAssignees().size());
        return tasks;
    }

    @Transactional
    public Task getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        task.getAssignees().size();
        return task;
    }

    public Task createTask(Task task, Long boardId) {
        Board board = boardRepository.findById(boardId).orElseThrow(() -> new RuntimeException("Board not found"));
        task.setBoard(board);
        return taskRepository.save(task);
    }

    @Transactional
    public Task updateTask(Long id, Task updatedTask) {
        Task existingTask = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setStatus(updatedTask.getStatus());
        Task saved = taskRepository.save(existingTask);
        saved.getAssignees().size();
        return saved;
    }

    public void deleteTaskById(Long id) {
        taskRepository.deleteById(id);
    }

    @Transactional
    public Task assignUserToTask(Long taskId, Long userId) {
        Task task = getTaskById(taskId);
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        task.getAssignees().add(user);
        return taskRepository.save(task);
    }

    @Transactional
    public Task unassignUserFromTask(Long taskId, Long userId) {
        Task task = getTaskById(taskId);
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        task.getAssignees().remove(user);
        return taskRepository.save(task);
    }
}