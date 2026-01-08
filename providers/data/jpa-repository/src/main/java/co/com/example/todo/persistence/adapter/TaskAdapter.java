package co.com.example.todo.persistence.adapter;

import co.com.example.todo.logic.TaskOperations;
import co.com.example.todo.model.TaskDto;
import co.com.example.todo.persistence.entity.TaskEntity;
import co.com.example.todo.persistence.mapper.TaskMapper;
import co.com.example.todo.persistence.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class TaskAdapter implements TaskOperations {

    private final TaskRepository repository;
    private final TaskMapper mapper;


    @Override
    public Mono<TaskDto> save(TaskDto dto) {
        TaskEntity entity = mapper.toEntity(dto);
        System.out.println(">> Persistiendo TaskEntity: title=" + entity.getTitle());
        return repository.save(entity)
                .map(mapper::toDto);

    }

}
