package com.vugar.ecommerce.service;

import com.vugar.ecommerce.dto.order.OrderRequest;
import com.vugar.ecommerce.dto.order.OrderResponse;
import com.vugar.ecommerce.entity.Order;
import com.vugar.ecommerce.entity.OrderItem;
import com.vugar.ecommerce.entity.Product;
import com.vugar.ecommerce.entity.User;
import com.vugar.ecommerce.mapper.OrderMapper;
import com.vugar.ecommerce.repository.OrderRepository;
import com.vugar.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderResponse create(OrderRequest request, User user) {

        Order order = Order.builder()
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        List<OrderItem> items = request.getItems().stream().map(i -> {

            Product product = productRepository.findById(i.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            return OrderItem.builder()
                    .product(product)
                    .quantity(i.getQuantity())
                    .price(product.getPrice())
                    .order(order)
                    .build();

        }).toList();

        order.setItems(items);

        Order saved = orderRepository.save(order);

        return OrderMapper.toResponse(saved);
    }
}
