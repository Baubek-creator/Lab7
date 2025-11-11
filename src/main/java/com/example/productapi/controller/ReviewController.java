package com.example.productapi.controller;

import com.example.productapi.dto.ReviewDto;
import com.example.productapi.service.ReviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @PostMapping
    public ReviewDto create(@RequestBody ReviewDto dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public ReviewDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<ReviewDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public ReviewDto update(@PathVariable Long id, @RequestBody ReviewDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
