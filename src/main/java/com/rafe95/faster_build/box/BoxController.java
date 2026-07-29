package com.rafe95.faster_build.box;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boxes")
public class BoxController {

    private final BoxService boxService;

    public BoxController(BoxService boxService) {
        this.boxService = boxService;
    }

    @GetMapping
    public List<Box> getAll() {
        return boxService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Box> getById(@PathVariable Long id) {
        return boxService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Box create(@RequestBody Box box) {
        return boxService.save(box);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Box> update(@PathVariable Long id, @RequestBody Box box) {
        return boxService.findById(id)
                .map(existing -> {
                    box.setId(id);
                    return ResponseEntity.ok(boxService.save(box));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boxService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
