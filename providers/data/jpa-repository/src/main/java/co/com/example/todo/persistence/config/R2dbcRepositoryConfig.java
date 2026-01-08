package co.com.example.todo.persistence.config;


import co.com.example.todo.persistence.adapter.TaskAdapter;
import co.com.example.todo.persistence.mapper.TaskMapper;
import co.com.example.todo.persistence.repository.TaskRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.config.EnableR2dbcAuditing;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@Configuration
@EnableR2dbcRepositories(basePackages = "co.com.example.todo.persistence")
@EnableR2dbcAuditing
public class R2dbcRepositoryConfig {

    @Bean
    TaskAdapter taskAdapter(
            TaskRepository repository,
            TaskMapper mapper
    ) {
        return new TaskAdapter(repository, mapper);
    }
}
