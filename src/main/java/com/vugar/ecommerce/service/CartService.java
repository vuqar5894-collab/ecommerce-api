package com.vugar.ecommerce.service;

import com.vugar.ecommerce.dto.cart.AddToCartRequest;
import com.vugar.ecommerce.entity.Cart;
import com.vugar.ecommerce.entity.CartItem;
import com.vugar.ecommerce.entity.Product;
import com.vugar.ecommerce.entity.User;
import com.vugar.ecommerce.repository.CartItemRepository;
import com.vugar.ecommerce.repository.CartRepository;
import com.vugar.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;

    public void addToCart(Long userId, AddToCartRequest request) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> {

                    User user = new User();
                    user.setId(userId);

                    return cartRepository.save(
                            Cart.builder()
                                    .user(user)
                                    .build()
                    );
                });

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = CartItem.builder()
                .cart(cart)
                .product(product)
                .quantity(request.getQuantity())
                .price(product.getPrice())
                .build();

        cartItemRepository.save(item);
    }
}