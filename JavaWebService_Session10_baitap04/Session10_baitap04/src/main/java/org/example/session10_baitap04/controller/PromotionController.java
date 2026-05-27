package org.example.session10_baitap04.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap04.model.dto.ApplyPromoRequest;
import org.example.session10_baitap04.model.dto.CreatePromotionRequest;
import org.example.session10_baitap04.model.entity.Order;
import org.example.session10_baitap04.model.entity.Promotion;
import org.example.session10_baitap04.service.PromotionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
@Slf4j
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public ResponseEntity<Promotion> createPromotion(@Valid @RequestBody CreatePromotionRequest request) {
        log.info("POST /api/promo - Tạo mã khuyến mãi");
        Promotion promo = promotionService.createPromotion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(promo);
    }

    @PostMapping("/apply")
    public ResponseEntity<Order> applyPromotion(@Valid @RequestBody ApplyPromoRequest request) {
        log.info("POST /api/promo/apply - Áp dụng mã khuyến mãi");
        Order order = promotionService.applyPromotion(request);
        return ResponseEntity.ok(order);
    }
}