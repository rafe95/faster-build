package com.rafe95.faster_build.box;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("box")
class BoxControllerTest {

    private BoxController boxController;
    private BoxService boxService;

    @BeforeEach
    void setUp() {
        boxService = new BoxService();
        boxController = new BoxController(boxService);
    }

    @Test
    void getAll_ShouldReturnList() {
        Box box = new Box(null, 10.5, true, "Red", "Cardboard");
        boxService.save(box);

        List<Box> result = boxController.getAll();
        assertEquals(1, result.size());
        assertEquals("Red", result.get(0).getColor());
    }

    @Test
    void getById_ShouldReturnBox_WhenExists() {
        Box box = new Box(null, 10.5, true, "Red", "Cardboard");
        Box saved = boxService.save(box);

        ResponseEntity<Box> response = boxController.getById(saved.getId());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Red", response.getBody().getColor());
    }

    @Test
    void getById_ShouldReturnNotFound_WhenNotExists() {
        ResponseEntity<Box> response = boxController.getById(1L);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void create_ShouldReturnCreatedBox() {
        Box box = new Box(null, 5.0, false, "Blue", "Plastic");
        Box result = boxController.create(box);

        assertNotNull(result.getId());
        assertEquals("Blue", result.getColor());
    }

    @Test
    void update_ShouldReturnUpdatedBox_WhenExists() {
        Box box = new Box(null, 5.0, false, "Blue", "Plastic");
        Box saved = boxService.save(box);

        Box updateInfo = new Box(null, 7.5, false, "Green", "Metal");
        ResponseEntity<Box> response = boxController.update(saved.getId(), updateInfo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Green", response.getBody().getColor());
    }

    @Test
    void delete_ShouldReturnNoContent() {
        Box box = new Box(null, 10.5, true, "Red", "Cardboard");
        Box saved = boxService.save(box);

        ResponseEntity<Void> response = boxController.delete(saved.getId());
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertTrue(boxService.findById(saved.getId()).isEmpty());
    }
}
