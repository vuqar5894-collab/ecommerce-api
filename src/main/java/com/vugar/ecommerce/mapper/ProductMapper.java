package com.vugar.ecommerce.mapper;

import com.vugar.ecommerce.dto.product.ProductResponse;
import com.vugar.ecommerce.entity.Product;

public class ProductMapper {

    public static ProductResponse toResponse(Product product) {

        String categoryName = null;

        if (product.getCategory() != null) {
            categoryName = product.getCategory().getName();
        }

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .categoryName(categoryName)
                .build();
    }
}