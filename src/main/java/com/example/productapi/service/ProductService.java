package com.example.productapi.service;

import com.example.productapi.dto.ProductDto;
import java.util.List;

public interface ProductService {
    ProductDto create(ProductDto dto);
    ProductDto getById(Long id);
    List<ProductDto> getAll();
    ProductDto update(Long id, ProductDto dto);
    void delete(Long id);
}
