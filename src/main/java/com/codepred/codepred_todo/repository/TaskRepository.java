package com.codepred.codepred_todo.repository;

import com.codepred.codepred_todo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}