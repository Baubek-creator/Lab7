package com.example.productapi.dto;

import java.time.LocalDateTime;

public class ReviewDto {

    private Long id;
    private String text;
    private int rating;
    private LocalDateTime createdAt;

    public ReviewDto() {}

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
