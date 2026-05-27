package org.example.session10_baitap01.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap01.model.dto.CartItemRequest;
import org.example.session10_baitap01.model.entity.CartItem;
import org.example.session10_baitap01.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@Valid @RequestBody CartItemRequest request) {
        log.info("Nhận request POST /api/cart/add: {}", request);
        CartItem savedItem = cartService.addOrUpdateCartItem(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCartByUser(@PathVariable String userId) {
        log.info("Nhận request GET /api/cart/{}", userId);
        List<CartItem> items = cartService.getCartItemsByUserId(userId);
        return ResponseEntity.ok(items);
    }
    @GetMapping
    public ResponseEntity<List<CartItem>> getAllCartItems() {
        log.info("Nhận request GET /api/cart");
        return ResponseEntity.ok(cartService.getAllCartItems());
    }

    @GetMapping("/item/{id}")
    public ResponseEntity<CartItem> getCartItemById(@PathVariable Long id) {
        log.info("Nhận request GET /api/cart/item/{}", id);
        return ResponseEntity.ok(cartService.getCartItemById(id));
    }

    @DeleteMapping("/item/{id}")
    public ResponseEntity<Void> deleteCartItem(@PathVariable Long id) {
        log.info("Nhận request DELETE /api/cart/item/{}", id);
        cartService.deleteCartItem(id);
        return ResponseEntity.noContent().build();
    }
}