package org.todo.todo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.todo.todo.model.TodoList;
import org.todo.todo.service.RecordService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class ApiController {

private final RecordService recordService;

    public ApiController(RecordService recordService) {
        this.recordService = recordService;
    }


    @GetMapping("/get/{id}")
    public Mono<TodoList> getItem(@PathVariable Long id) {
        return recordService.geRecordById(id)
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(HttpStatus.NOT_FOUND)
                ));
    }

    @GetMapping("/list")
    public Flux<TodoList> getRecords() {
        return recordService.findAll();
    }

    @PostMapping
    public Mono<TodoList> create(@RequestBody TodoList todo) {
        return recordService.saveTodo(todo);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {

        return recordService.geRecordById(id)
                .flatMap(r -> recordService.deleteRecord(id))
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }
}
