package com.vugar.ecommerce.service;

import com.vugar.ecommerce.dto.product.ProductRequest;
import com.vugar.ecommerce.dto.product.ProductResponse;
import com.vugar.ecommerce.entity.Category;
import com.vugar.ecommerce.entity.Product;
import com.vugar.ecommerce.mapper.ProductMapper;
import com.vugar.ecommerce.repository.CategoryRepository;
import com.vugar.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductResponse create(ProductRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(category)
                .build();

        Product saved = productRepository.save(product);

        return ProductMapper.toResponse(saved);
    }
    public List<ProductResponse> getAll() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }
    public Page<ProductResponse> getAll(int page, int size) {

        Page<Product> products = productRepository.findAll(PageRequest.of(page, size));

        return products.map(ProductMapper::toResponse);
    }
    public Page<ProductResponse> search(String name, int page, int size) {

        Page<Product> products =
                productRepository.findByNameContainingIgnoreCase(
                        name,
                        PageRequest.of(page, size)
                );

        return products.map(ProductMapper::toResponse);
    }
}