package com.rafe95.faster_build.box;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Box {
    private Long id;
    private double weight;
    private boolean isEmpty;
    private String color;
    private String material;
}
