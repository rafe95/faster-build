package com.rafe95.faster_build.todo;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {
    private final List<Todo> todos = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public List<Todo> findAll() {
        return new ArrayList<>(todos);
    }

    public Optional<Todo> findById(Long id) {
        return todos.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public Todo save(Todo todo) {
        if (todo.getId() == null) {
            todo.setId(counter.incrementAndGet());
            todos.add(todo);
        } else {
            findById(todo.getId()).ifPresent(existing -> {
                int index = todos.indexOf(existing);
                todos.set(index, todo);
            });
        }
        return todo;
    }

    public void deleteById(Long id) {
        todos.removeIf(t -> t.getId().equals(id));
    }
}
