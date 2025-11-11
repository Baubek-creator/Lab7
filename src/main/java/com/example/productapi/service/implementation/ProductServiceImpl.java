package com.example.productapi.service.implementation;

import com.example.productapi.dto.ProductDto;
import com.example.productapi.entity.Product;
import com.example.productapi.mapper.ProductMapper;
import com.example.productapi.repository.ProductRepository;
import com.example.productapi.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    public ProductServiceImpl(ProductRepository repo, ProductMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public ProductDto create(ProductDto dto) {
        Product entity = mapper.toEntity(dto);
        Product saved = repo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public ProductDto getById(Long id) {
        Optional<Product> product = repo.findById(id);
        return product.map(mapper::toDto).orElse(null);
    }

    @Override
    public List<ProductDto> getAll() {
        return repo.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDto update(Long id, ProductDto dto) {
        Optional<Product> optional = repo.findById(id);
        if (optional.isPresent()) {
            Product existing = optional.get();
            existing.setName(dto.getName());
            existing.setDescription(dto.getDescription());
            existing.setPrice(dto.getPrice());
            existing.setQuantity(dto.getQuantity());
            // Обновляем связи при желании (можно оставить простым)
            Product updated = repo.save(existing);
            return mapper.toDto(updated);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
