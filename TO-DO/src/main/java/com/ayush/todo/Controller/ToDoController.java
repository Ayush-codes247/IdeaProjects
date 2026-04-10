package com.ayush.todo.Controller;

import com.ayush.todo.Model.ToDo;
import com.ayush.todo.repository.ToDoRepository;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class ToDoController {
    private final ToDoRepository repository;


    public ToDoController(ToDoRepository repository, ResourceLoader resourceLoader) {
        this.repository = repository;
    }

    @GetMapping
    public List<ToDo> getAllTodos() {
        return repository.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<ToDo> getTodoById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ToDo> createTodo(@RequestBody ToDo todo){
        todo.setId(null);
        ToDo savedTodo = repository.save(todo);
        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ToDo> updateToDo(@PathVariable Long id, @RequestBody ToDo updatedTodo){
        return repository.findById(id)
                .map(existingTodo -> {
                    updatedTodo.setId(id);
                    return ResponseEntity.ok(repository.save(updatedTodo));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  deleteTodo(@PathVariable Long id){
        if(repository.existsById(id)){
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
