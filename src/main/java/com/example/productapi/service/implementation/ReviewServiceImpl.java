package com.example.productapi.service.implementation;

import com.example.productapi.dto.ReviewDto;
import com.example.productapi.entity.Review;
import com.example.productapi.mapper.ReviewMapper;
import com.example.productapi.repository.ReviewRepository;
import com.example.productapi.service.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repo;
    private final ReviewMapper mapper;

    public ReviewServiceImpl(ReviewRepository repo, ReviewMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public ReviewDto create(ReviewDto dto) {
        Review entity = mapper.toEntity(dto);
        Review saved = repo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public ReviewDto getById(Long id) {
        Optional<Review> review = repo.findById(id);
        return review.map(mapper::toDto).orElse(null);
    }

    @Override
    public List<ReviewDto> getAll() {
        return repo.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ReviewDto update(Long id, ReviewDto dto) {
        Optional<Review> optional = repo.findById(id);
        if (optional.isPresent()) {
            Review existing = optional.get();
            existing.setText(dto.getText());
            existing.setRating(dto.getRating());
            Review updated = repo.save(existing);
            return mapper.toDto(updated);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
