package com.vugar.ecommerce.controller;

import com.vugar.ecommerce.dto.cart.AddToCartRequest;
import com.vugar.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public void addToCart(@RequestBody AddToCartRequest request) {

        Long userId = 1L;
        cartService.addToCart(userId, request);
    }
}