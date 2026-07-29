package com.rafe95.faster_build.box;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BoxService {
    private final List<Box> boxes = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public List<Box> findAll() {
        return new ArrayList<>(boxes);
    }

    public Optional<Box> findById(Long id) {
        return boxes.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Box save(Box box) {
        if (box.getId() == null) {
            box.setId(counter.incrementAndGet());
            boxes.add(box);
        } else {
            findById(box.getId()).ifPresent(existing -> {
                int index = boxes.indexOf(existing);
                boxes.set(index, box);
            });
        }
        return box;
    }

    public void deleteById(Long id) {
        boxes.removeIf(b -> b.getId().equals(id));
    }
}
