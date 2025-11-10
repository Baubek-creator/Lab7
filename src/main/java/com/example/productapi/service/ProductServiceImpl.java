package com.example.productapi.service;

import com.example.productapi.dto.ProductDto;
import com.example.productapi.entity.Product;
import com.example.productapi.exception.ResourceNotFoundException;
import com.example.productapi.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public ProductDto create(ProductDto dto) {
        Product entity = dto.toEntity();
        Product saved = repo.save(entity);
        return saved.toDto();
    }

    @Override
    public ProductDto getById(Long id) {
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return p.toDto();
    }

    @Override
    public List<ProductDto> getAll() {
        return repo.findAll().stream().map(Product::toDto).collect(Collectors.toList());
    }

    @Override
    public ProductDto update(Long id, ProductDto dto) {
        Product existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setQuantity(dto.getQuantity());
        Product saved = repo.save(existing);
        return saved.toDto();
    }

    @Override
    public void delete(Long id) {
        Product existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        repo.delete(existing);
    }
}
