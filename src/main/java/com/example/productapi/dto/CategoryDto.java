package com.example.productapi.dto;

public class CategoryDto {

    private Long id;
    private String name;

    public CategoryDto() {}

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
