package com.rafe95.faster_build.todo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    private Long id;
    private String taskName;
    private boolean completed;
    private String assignee;
    private LocalDate dueDate;
    private LocalDate createdAt;
}
