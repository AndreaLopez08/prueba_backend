package co.com.example.todo.microservice;

//TODO por favor cambie el paquete co.com.proteccion.todo.* que aparece en todo el demo por un paquete apropiado
//TODO para su aplicacion.

import co.com.example.todo.logic.TaskOperations;
import co.com.example.todo.usecase.TaskUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Registro de los Casos de uso de la aplicacion.
 *
 * Los casos de uso son la parte de la arquitectura limpia donde se define la logica de negocio.
 *
 * Los casos de uso deben estar en el modulo domain/usecase
 *
 */
@Configuration
public class UseCaseConfiguration {
    @Bean
    TaskUseCase taskUseCase(TaskOperations taskOperations){
        return  new TaskUseCase(taskOperations);
    }
}
