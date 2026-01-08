package co.com.example.todo.usecase;

import co.com.example.todo.logic.TaskOperations;
import co.com.example.todo.model.TaskDto;
import co.com.example.todo.model.TaskStatus;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.time.Instant;


@RequiredArgsConstructor
public class TaskUseCase {
    private final TaskOperations taskOperations;

    public Mono<TaskDto> create(String title,
                                String description,
                                Instant dueDate,
                                String ownerUserId,
                                String assignedUserId) {

        // Validaciones (sin bloqueo)
        if (title == null || title.isBlank()) {
            return Mono.error(new IllegalArgumentException("title es obligatorio"));
        }
        if (ownerUserId == null || ownerUserId.isBlank()) {
            return Mono.error(new IllegalArgumentException("ownerUserId es obligatorio"));
        }
        if (dueDate != null && dueDate.isBefore(Instant.now())) {
            return Mono.error(new IllegalArgumentException("dueDate no puede ser en el pasado"));
        }

        // Construimos el DTO en memoria
        TaskDto toSave = TaskDto.builder()
                .title(title.trim())
                .description(description)
                .status(TaskStatus.TODO)
                .dueDate(dueDate)
                .ownerUserId(ownerUserId)
                .assignedUserId(assignedUserId)
                .build();

        // Encadenamos con la operación reactiva de R2DBC (no bloqueante)
        return Mono.just(toSave)
                .flatMap(taskOperations::save); // save retorna Mono<TaskDto>
    }
}


