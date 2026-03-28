package com.codepred.codepred_todo.service;

import com.codepred.codepred_todo.dto.TaskRequest;
import com.codepred.codepred_todo.dto.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse createTask(TaskRequest request);
    List<TaskResponse> getAllTasks();
    TaskResponse getTaskById(Long id);
    TaskResponse updateTask(Long id, TaskRequest request);
    void deleteTask(Long id);
}