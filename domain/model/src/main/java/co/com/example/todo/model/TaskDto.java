package co.com.example.todo.model;

import lombok.*;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private Instant dueDate;
    private String ownerUserId;
    private String assignedUserId;
}
