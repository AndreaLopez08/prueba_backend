package co.com.example.todo.model;

import  lombok.*;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private  Long id;

    private String username;

    private String passwordHash;

    private Set<Role> roles;
}