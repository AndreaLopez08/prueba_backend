package co.com.example.todo.persistence.repository;

import co.com.example.todo.persistence.entity.TaskEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface TaskRepository extends ReactiveCrudRepository<TaskEntity, Long> {
}
