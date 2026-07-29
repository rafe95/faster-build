package com.rafe95.faster_build.todo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("todo")
class TodoControllerTest {

    private TodoController todoController;
    private TodoService todoService;

    @BeforeEach
    void setUp() {
        todoService = new TodoService();
        todoController = new TodoController(todoService);
    }

    @Test
    void getAll_ShouldReturnList() {
        Todo todo = new Todo(null, "Test Task", false, "User", LocalDate.now(), LocalDate.now());
        todoService.save(todo);

        List<Todo> result = todoController.getAll();
        assertEquals(1, result.size());
        assertEquals("Test Task", result.get(0).getTaskName());
    }

    @Test
    void getById_ShouldReturnTodo_WhenExists() {
        Todo todo = new Todo(null, "Test Task", false, "User", LocalDate.now(), LocalDate.now());
        Todo saved = todoService.save(todo);

        ResponseEntity<Todo> response = todoController.getById(saved.getId());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Test Task", response.getBody().getTaskName());
    }

    @Test
    void getById_ShouldReturnNotFound_WhenNotExists() {
        ResponseEntity<Todo> response = todoController.getById(1L);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void create_ShouldReturnCreatedTodo() {
        Todo todo = new Todo(null, "New Task", false, "User", LocalDate.now(), LocalDate.now());
        Todo result = todoController.create(todo);

        assertNotNull(result.getId());
        assertEquals("New Task", result.getTaskName());
    }

    @Test
    void update_ShouldReturnUpdatedTodo_WhenExists() {
        Todo todo = new Todo(null, "Initial Task", false, "User", LocalDate.now(), LocalDate.now());
        Todo saved = todoService.save(todo);

        Todo updateInfo = new Todo(null, "Updated Task", true, "User", LocalDate.now(), LocalDate.now());
        ResponseEntity<Todo> response = todoController.update(saved.getId(), updateInfo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Updated Task", response.getBody().getTaskName());
    }

    @Test
    void delete_ShouldReturnNoContent() {
        Todo todo = new Todo(null, "To Delete", false, "User", LocalDate.now(), LocalDate.now());
        Todo saved = todoService.save(todo);

        ResponseEntity<Void> response = todoController.delete(saved.getId());
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertTrue(todoService.findById(saved.getId()).isEmpty());
    }
}
