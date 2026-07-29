package com.rafe95.faster_build.todo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@Tag("todo")
class TodoServiceTest {

    private TodoService todoService;

    @BeforeEach
    void setUp() {
        todoService = new TodoService();
    }

    @Test
    void findAll_ShouldReturnAllTodos() {
        Todo todo = new Todo(null, "Test Task", false, "User", LocalDate.now(), LocalDate.now());
        todoService.save(todo);
        
        List<Todo> todos = todoService.findAll();
        assertEquals(1, todos.size());
    }

    @Test
    void findById_ShouldReturnTodo_WhenExists() {
        Todo todo = new Todo(null, "Test Task", false, "User", LocalDate.now(), LocalDate.now());
        Todo saved = todoService.save(todo);
        
        Optional<Todo> found = todoService.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Test Task", found.get().getTaskName());
    }

    @Test
    void save_ShouldCreateNewTodo_WhenIdIsNull() {
        Todo todo = new Todo(null, "New Task", false, "User", LocalDate.now(), LocalDate.now());
        Todo saved = todoService.save(todo);
        
        assertNotNull(saved.getId());
        assertEquals("New Task", saved.getTaskName());
    }

    @Test
    void save_ShouldUpdateExistingTodo_WhenIdIsProvided() {
        Todo todo = new Todo(null, "Initial Task", false, "User", LocalDate.now(), LocalDate.now());
        Todo saved = todoService.save(todo);
        
        saved.setTaskName("Updated Task");
        Todo updated = todoService.save(saved);
        
        assertEquals("Updated Task", updated.getTaskName());
        assertEquals(1, todoService.findAll().size());
    }

    @Test
    void deleteById_ShouldRemoveTodo() {
        Todo todo = new Todo(null, "To Delete", false, "User", LocalDate.now(), LocalDate.now());
        Todo saved = todoService.save(todo);
        
        todoService.deleteById(saved.getId());
        
        assertTrue(todoService.findById(saved.getId()).isEmpty());
    }
}
