package co.com.example.todo.rest;

import co.com.example.todo.model.TaskDto;
import co.com.example.todo.request.CreateTaskRequest;
import co.com.example.todo.usecase.TaskUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.scheduler.Schedulers;

/**
 * Entrypoint reactivo para operaciones de Tareas usando Spring WebFlux.
 */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Validated
public class TaskController {

    private final TaskUseCase taskUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<TaskDto> createTask(@Valid @RequestBody CreateTaskRequest req) {
        return taskUseCase.create(
                        req.getTitle(),
                        req.getDescription(),
                        req.getDueDate(),
                        req.getOwnerUserId(),
                        req.getAssignedUserId()
                )
                // Orquestación: ejecuta la cadena en un scheduler apto para tareas bloqueantes
                .subscribeOn(Schedulers.boundedElastic())
                // Opcional: cambiar el hilo donde se hacen operadores posteriores
                // .publishOn(Schedulers.parallel())
                // Manejo de errores controlado para responder 400 en casos de validación
                .onErrorResume(IllegalArgumentException.class, ex ->
                        Mono.error(new org.springframework.web.server.ResponseStatusException(
                                HttpStatus.BAD_REQUEST, ex.getMessage()
                        ))
                );
    }
}
