package org.todo.todo.repository;


import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.todo.todo.model.TodoList;

public interface RecordRepo
        extends ReactiveCrudRepository<TodoList, Long> {
}