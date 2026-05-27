package org.example.session10_baitap01.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap01.model.dto.CartItemRequest;
import org.example.session10_baitap01.model.entity.CartItem;
import org.example.session10_baitap01.respository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartItemRepository cartItemRepository;

    @Transactional
    public CartItem addOrUpdateCartItem(CartItemRequest request) {
        log.info("Bắt đầu xử lý thêm sản phẩm vào giỏ hàng: userId={}, productId={}, quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());
        return cartItemRepository.findByUserIdAndProductId(request.getUserId(), request.getProductId())
                .map(existingItem -> {
                    int newQuantity = existingItem.getQuantity() + request.getQuantity();
                    existingItem.setQuantity(newQuantity);
                    CartItem saved = cartItemRepository.save(existingItem);
                    log.info("Đã cập nhật số lượng sản phẩm: userId={}, productId={}, quantity cũ={}, quantity mới={}",
                            request.getUserId(), request.getProductId(), existingItem.getQuantity() - request.getQuantity(), newQuantity);
                    return saved;
                })
                .orElseGet(() -> {
                    CartItem newItem = CartItem.builder()
                            .userId(request.getUserId())
                            .productId(request.getProductId())
                            .quantity(request.getQuantity())
                            .build();
                    CartItem saved = cartItemRepository.save(newItem);
                    log.info("Đã thêm mới sản phẩm vào giỏ hàng: userId={}, productId={}, quantity={}",
                            request.getUserId(), request.getProductId(), request.getQuantity());
                    return saved;
                });
    }

    public List<CartItem> getCartItemsByUserId(String userId) {
        log.info("Truy vấn giỏ hàng của userId={}", userId);
        List<CartItem> items = cartItemRepository.findByUserId(userId);
        log.info("Tìm thấy {} sản phẩm trong giỏ hàng của userId={}", items.size(), userId);
        return items;
    }
    public List<CartItem> getAllCartItems() {
        log.info("Lấy tất cả cart items");
        return cartItemRepository.findAll();
    }

    public CartItem getCartItemById(Long id) {
        log.info("Lấy cart item theo id={}", id);
        return cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy CartItem với id=" + id));
    }

    public void deleteCartItem(Long id) {
        log.info("Xóa cart item với id={}", id);
        cartItemRepository.deleteById(id);
    }
}
