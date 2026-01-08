package co.com.example.todo.persistence.mapper;

import co.com.example.todo.model.TaskDto;
import co.com.example.todo.persistence.entity.TaskEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    // DTO -> Entity: id y auditoría los maneja la BD
    TaskEntity toEntity(TaskDto dto);

    //Entity -> DTO (incluye auditoría)
    TaskDto toDto(TaskEntity entity);
}
