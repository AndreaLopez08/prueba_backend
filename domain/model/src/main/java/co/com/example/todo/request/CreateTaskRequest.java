package co.com.example.todo.request;

import lombok.*;
import java.time.Instant;

@Getter @Setter
public class CreateTaskRequest {
    private String title;
    private String description;
    private Instant dueDate;
    private String ownerUserId;      // el que crea (o el autenticado)
    private String assignedUserId;   // opcional
}

