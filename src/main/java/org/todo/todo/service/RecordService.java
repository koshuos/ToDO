package org.todo.todo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.todo.todo.model.TodoList;
import org.todo.todo.repository.RecordRepo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RecordService {

    private final RecordRepo recordRepo;

    public Flux<TodoList> findAll() {
        return recordRepo.findAll();
    }

    public Mono<TodoList> saveTodo(TodoList saveTodo) {
        return recordRepo.save(saveTodo);
    }

    public Mono<TodoList> geRecordById(Long id) {
        return recordRepo.findById(id);
    }

    public Mono<Void> deleteRecord(Long id) {
        return recordRepo.deleteById(id);
    }

}
