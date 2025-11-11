package com.example.productapi.service.implementation;

import com.example.productapi.dto.CategoryDto;
import com.example.productapi.entity.Category;
import com.example.productapi.mapper.CategoryMapper;
import com.example.productapi.repository.CategoryRepository;
import com.example.productapi.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repo;
    private final CategoryMapper mapper;

    public CategoryServiceImpl(CategoryRepository repo, CategoryMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public CategoryDto create(CategoryDto dto) {
        Category entity = mapper.toEntity(dto);
        Category saved = repo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public CategoryDto getById(Long id) {
        Optional<Category> category = repo.findById(id);
        return category.map(mapper::toDto).orElse(null);
    }

    @Override
    public List<CategoryDto> getAll() {
        return repo.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto update(Long id, CategoryDto dto) {
        Optional<Category> optional = repo.findById(id);
        if (optional.isPresent()) {
            Category existing = optional.get();
            existing.setName(dto.getName());
            Category updated = repo.save(existing);
            return mapper.toDto(updated);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
