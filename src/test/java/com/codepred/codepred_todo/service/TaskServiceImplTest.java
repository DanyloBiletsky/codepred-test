package com.codepred.codepred_todo.service;

import com.codepred.codepred_todo.dto.TaskRequest;
import com.codepred.codepred_todo.entity.Task;
import com.codepred.codepred_todo.entity.TaskStatus;
import com.codepred.codepred_todo.exception.ResourceNotFoundException;
import com.codepred.codepred_todo.mapper.TaskMapper;
import com.codepred.codepred_todo.repository.TaskRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @Spy
    private TaskMapper taskMapper = Mappers.getMapper(TaskMapper.class);

    @InjectMocks
    private TaskServiceImpl taskService;

    static class TestData {
        static final Long testId = 1L;
        static final String testTitle = "Master Spring Boot";
        static final String testDescription = "Complete the ToDo project with MapStruct and Docker";
        static final TaskStatus testStatus = TaskStatus.NEW;
        static final String taskNotFoundMessage = "Task not found with id: ";
    }

    @Test
    @DisplayName("createTask: Should save and return Response when Request is valid")
    void createTask_ShouldSaveAndReturnResponse_When_RequestIsValid() {
        // Given
        var request = new TaskRequest(TestData.testTitle, TestData.testDescription, TestData.testStatus);

        // When
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task savedTask = invocation.getArgument(0);
            savedTask.setId(TestData.testId);
            savedTask.setCreatedAt(LocalDateTime.now());
            return savedTask;
        });

        var result = taskService.createTask(request);

        // Then
        var taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).save(taskCaptor.capture());
        var savedTask = taskCaptor.getValue();

        assertAll("Verify createTask state",
                () -> assertNotNull(result),
                () -> assertEquals(TestData.testTitle, result.title()),
                () -> assertEquals(TestData.testId, result.id()),
                () -> assertEquals(TestData.testDescription, savedTask.getDescription())
        );
    }

    @Test
    @DisplayName("getTaskById: Should return Response when Task exists")
    void getTaskById_ShouldReturnResponse_When_TaskExists() {
        // Given
        var task = new Task();
        task.setId(TestData.testId);
        task.setTitle(TestData.testTitle);
        task.setStatus(TestData.testStatus);

        when(taskRepository.findById(TestData.testId)).thenReturn(Optional.of(task));

        // When
        var result = taskService.getTaskById(TestData.testId);

        // Then
        assertAll("Verify getTaskById state",
                () -> assertNotNull(result),
                () -> assertEquals(TestData.testId, result.id()),
                () -> assertEquals(TestData.testTitle, result.title())
        );
        verify(taskRepository, times(1)).findById(TestData.testId);
    }

    @Test
    @DisplayName("getTaskById: Should throw ResourceNotFoundException when Task does not exist")
    void getTaskById_ShouldThrowResourceNotFoundException_When_TaskDoesNotExist() {
        // Given
        when(taskRepository.findById(TestData.testId)).thenReturn(Optional.empty());

        // When & Then
        var exception = assertThrows(ResourceNotFoundException.class,
                () -> taskService.getTaskById(TestData.testId));

        assertTrue(exception.getMessage().contains(TestData.taskNotFoundMessage));
        verify(taskRepository, times(1)).findById(TestData.testId);
    }

    @Test
    @DisplayName("getAllTasks: Should return list of TaskResponses")
    void getAllTasks_ShouldReturnListOfResponses_When_TasksExist() {
        // Given
        var task = new Task();
        task.setTitle(TestData.testTitle);
        when(taskRepository.findAll()).thenReturn(List.of(task));

        // When
        var result = taskService.getAllTasks();

        // Then
        assertAll("Verify getAllTasks state",
                () -> assertNotNull(result),
                () -> assertFalse(result.isEmpty()),
                () -> assertEquals(1, result.size()),
                () -> assertEquals(TestData.testTitle, result.get(0).title())
        );
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("updateTask: Should update fields and return Response when Task exists")
    void updateTask_ShouldUpdateFieldsAndReturnResponse_When_TaskExists() {
        // Given
        var updatedTitle = "New Title";
        var request = new TaskRequest(updatedTitle, TestData.testDescription, TaskStatus.IN_PROGRESS);

        var existingTask = new Task();
        existingTask.setId(TestData.testId);
        existingTask.setTitle(TestData.testTitle);

        when(taskRepository.findById(TestData.testId)).thenReturn(Optional.of(existingTask));

        // When
        var result = taskService.updateTask(TestData.testId, request);

        // Then
        assertAll("Verify updateTask state",
                () -> assertNotNull(result),
                () -> assertEquals(updatedTitle, result.title()),
                () -> assertEquals(TaskStatus.IN_PROGRESS, result.status()),
                () -> assertEquals(updatedTitle, existingTask.getTitle())
        );
        verify(taskRepository, times(1)).findById(TestData.testId);
    }

    @Test
    @DisplayName("deleteTask: Should call repository delete when Task exists")
    void deleteTask_ShouldCallDelete_When_TaskExists() {
        // Given
        when(taskRepository.existsById(TestData.testId)).thenReturn(true);

        // When
        taskService.deleteTask(TestData.testId);

        // Then
        verify(taskRepository, times(1)).existsById(TestData.testId);
        verify(taskRepository, times(1)).deleteById(TestData.testId);
    }
}