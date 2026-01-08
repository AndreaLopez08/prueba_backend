package co.com.example.todo.usecase;

import co.com.example.todo.logic.UserOperations;
import co.com.example.todo.model.Role;
import co.com.example.todo.model.UserDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

public class UserUseCase {
    private final UserOperations userOperations;
    public UserUseCase(UserOperations userOperations){
        this.userOperations = userOperations;
    }
    public Mono<UserDto> createUser(String username, String passwordHash, Set<Role> roles){
        return Mono.fromCallable(() -> {
            UserDto user = UserDto.builder()
                    .username(username)
                    .passwordHash(passwordHash)
                    .roles(roles)
                    .build();
            return  userOperations.save(user);
        });
    }
    public Mono<UserDto> byUsername(String username){
        return Mono.fromCallable(() -> userOperations.findByUsername(username).orElse(null));
    }

    public Flux<UserDto> listAll(){
        return Mono.fromCallable(userOperations::findAll)
                .flatMapMany(Flux::fromIterable);
    }
}
