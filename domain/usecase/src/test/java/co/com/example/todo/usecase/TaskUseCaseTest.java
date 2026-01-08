//package co.com.example.todo.usecase;
//
//import co.com.example.todo.logic.TaskOperations;
//import co.com.example.todo.model.TaskDto;
//import org.junit.jupiter.api.Test;
//import java.time.Instant;
//import java.util.List;
//import java.util.Optional;
//import reactor.test.StepVerifier;
//class InMemoryTaskRepo implements TaskOperations {
//    java.util.Map<String, TaskDto> store = new java.util.concurrent.ConcurrentHashMap<>();
//    //@Override public TaskDto save(TaskDto t) { store.put(t.getId(), t); return t; }
//    @Override public Optional<TaskDto> findById(String id) { return Optional.ofNullable(store.get(id)); }
//    @Override public List<TaskDto> findAllByOwnerOrAssigned(String userId) { return store.values().stream().filter(t -> userId.equals(t.getOwnerUserId())||userId.equals(t.getAssignedUserId())).toList(); }
//    @Override public List<TaskDto> findAll() { return store.values().stream().toList(); }
//    @Override public void deleteById(String id) { store.remove(id); }
//}
//
//public class TaskUseCaseTest {
//    @Test
//    void createAndList() {
//        var uc = new TaskUseCase(new InMemoryTaskRepo());
//        var mono = uc.create("T1","desc", Instant.now(), "u1","u2");
//        StepVerifier.create(mono).expectNextMatches(t -> t.getTitle().equals("T1")).verifyComplete();
//        StepVerifier.create(uc.listForUser("u1", false).collectList())
//                .expectNextMatches(list -> list.size() == 1).verifyComplete();
//    }
//}
