package co.com.example.todo.logic;

import co.com.example.todo.model.TaskDto;
import reactor.core.publisher.Mono;


public interface TaskOperations {
    Mono<TaskDto> save(TaskDto taskDto);

}
