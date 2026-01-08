package co.com.example.todo.persistence.entity;

import co.com.example.todo.model.TaskStatus;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;


@Table("task")
@Data
public class TaskEntity {

    @Id
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;

    @Column("due_date")
    private Instant dueDate;
    @Column("owner_user_id")
    private String ownerUserId;
    @Column("assigned_user_id")
    private String assignedUserId;
}
