package com.example.productapi.service;

import com.example.productapi.dto.ReviewDto;
import java.util.List;

public interface ReviewService {
    ReviewDto create(ReviewDto dto);
    ReviewDto getById(Long id);
    List<ReviewDto> getAll();
    ReviewDto update(Long id, ReviewDto dto);
    void delete(Long id);
}
