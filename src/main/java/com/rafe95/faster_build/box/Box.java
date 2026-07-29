package com.rafe95.faster_build.box;

public class Box {
    private Long id;
    private double weight;
    private boolean isEmpty;
    private String color;
    private String material;

    public Box() {}

    public Box(Long id, double weight, boolean isEmpty, String color, String material) {
        this.id = id;
        this.weight = weight;
        this.isEmpty = isEmpty;
        this.color = color;
        this.material = material;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty(boolean empty) {
        isEmpty = empty;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
