package co.com.example.todo.logic;

import co.com.example.todo.model.UserDto;

import java.util.List;
import java.util.Optional;

public interface UserOperations {
    UserDto save(UserDto user);
    Optional<UserDto> findById(Long id);
    Optional<UserDto> findByUsername(String username);
    List<UserDto> findAll();
    void deleteById(Long id);

}
