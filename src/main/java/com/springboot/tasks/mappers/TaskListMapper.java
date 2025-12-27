package com.springboot.tasks.mappers;

import com.springboot.tasks.domain.dto.TaskListDto;
import com.springboot.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto dto);
    TaskListDto toDto(TaskList taskList);
}
