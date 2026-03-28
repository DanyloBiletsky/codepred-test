package com.codepred.codepred_todo.controller;

import com.codepred.codepred_todo.dto.TaskRequest;
import com.codepred.codepred_todo.dto.TaskResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(name = "Tasks", description = "Managing the list of tasks (TODO)")
public interface TaskApi {
    @Operation(summary = "Get all tasks", description = "Returns the complete list of all tasks")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "The list of tasks was found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = TaskResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping
    ResponseEntity<List<TaskResponse>> getAllTasks();

    @Operation(summary = "Create a new task", description = "Adds a new task to Database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "The task was created"),
            @ApiResponse(responseCode = "400", description = "Incorrect input data", content = @Content)
    })
    @PostMapping
    ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskDto);

    @Operation(summary = "Get the task by ID", description = "Returns the detailed info about the task by its identifier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found"),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content)
    })
    @GetMapping("/{id}")
    ResponseEntity<TaskResponse> getTaskById(@Parameter(description = "Task ID", example = "1") @PathVariable Long id);

    @Operation(summary = "Update the task", description = "Edits the existing task by its identifier")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Updated"),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content)
    })
    @PutMapping("/{id}")
    ResponseEntity<TaskResponse> updateTask(@Parameter(description = "Task ID") @PathVariable Long id,
                                            @Valid @RequestBody TaskRequest taskDto);

    @Operation(summary = "Delete the task", description = "Removes the task from Database")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content)
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteTask(@PathVariable Long id);
}