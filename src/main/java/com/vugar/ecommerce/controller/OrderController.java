package com.vugar.ecommerce.controller;

import com.vugar.ecommerce.dto.order.OrderRequest;
import com.vugar.ecommerce.dto.order.OrderResponse;
import com.vugar.ecommerce.entity.User;
import com.vugar.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse create(@RequestBody OrderRequest request) {

        User user = new User();
        user.setId(1L);

        return orderService.create(request, user);
    }
}
