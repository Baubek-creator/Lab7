package com.example.productapi.service;

import com.example.productapi.dto.CategoryDto;
import java.util.List;

public interface CategoryService {
    CategoryDto create(CategoryDto dto);
    CategoryDto getById(Long id);
    List<CategoryDto> getAll();
    CategoryDto update(Long id, CategoryDto dto);
    void delete(Long id);
}
