package com.springboot.tasks.mappers;

import com.springboot.tasks.domain.dto.TaskDto;
import com.springboot.tasks.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto dto);
    TaskDto toDto(Task task);
}
