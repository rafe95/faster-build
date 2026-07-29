package com.rafe95.faster_build.box;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@Tag("box")
class BoxServiceTest {

    private BoxService boxService;

    @BeforeEach
    void setUp() {
        boxService = new BoxService();
    }

    @Test
    void findAll_ShouldReturnAllBoxes() {
        Box box = new Box(null, 10.5, true, "Red", "Cardboard");
        boxService.save(box);
        
        List<Box> boxes = boxService.findAll();
        assertEquals(1, boxes.size());
    }

    @Test
    void findById_ShouldReturnBox_WhenExists() {
        Box box = new Box(null, 10.5, true, "Red", "Cardboard");
        Box saved = boxService.save(box);
        
        Optional<Box> found = boxService.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Red", found.get().getColor());
    }

    @Test
    void save_ShouldCreateNewBox_WhenIdIsNull() {
        Box box = new Box(null, 5.0, false, "Blue", "Plastic");
        Box saved = boxService.save(box);
        
        assertNotNull(saved.getId());
        assertEquals("Blue", saved.getColor());
    }

    @Test
    void save_ShouldUpdateExistingBox_WhenIdIsProvided() {
        Box box = new Box(null, 5.0, false, "Blue", "Plastic");
        Box saved = boxService.save(box);
        
        saved.setColor("Green");
        Box updated = boxService.save(saved);
        
        assertEquals("Green", updated.getColor());
        assertEquals(1, boxService.findAll().size());
    }

    @Test
    void deleteById_ShouldRemoveBox() {
        Box box = new Box(null, 10.5, true, "Red", "Cardboard");
        Box saved = boxService.save(box);
        
        boxService.deleteById(saved.getId());
        
        assertTrue(boxService.findById(saved.getId()).isEmpty());
    }
}
