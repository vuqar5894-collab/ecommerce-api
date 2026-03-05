package com.vugar.ecommerce.mapper;

import com.vugar.ecommerce.dto.order.OrderItemResponse;
import com.vugar.ecommerce.dto.order.OrderResponse;
import com.vugar.ecommerce.entity.Order;

import java.util.List;

public class OrderMapper {

    public static OrderResponse toResponse(Order order) {

        List<OrderItemResponse> items = order.getItems().stream()
                .map(i -> OrderItemResponse.builder()
                        .productName(i.getProduct().getName())
                        .quantity(i.getQuantity())
                        .price(i.getPrice())
                        .build())
                .toList();

        return OrderResponse.builder()
                .id(order.getId())
                .createdAt(order.getCreatedAt())
                .items(items)
                .build();
    }
}