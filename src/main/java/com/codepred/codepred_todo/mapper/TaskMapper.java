package com.codepred.codepred_todo.mapper;

import java.util.List;

import com.codepred.codepred_todo.dto.TaskRequest;
import com.codepred.codepred_todo.dto.TaskResponse;
import com.codepred.codepred_todo.entity.Task;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Task toEntity(TaskRequest request);

    TaskResponse toDto(Task task);

    List<TaskResponse> toResponsesList(List<Task> tasks);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromRequest(TaskRequest request, @MappingTarget Task task);
}