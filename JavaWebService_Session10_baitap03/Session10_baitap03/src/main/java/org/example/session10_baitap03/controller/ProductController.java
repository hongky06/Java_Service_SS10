package org.example.session10_baitap03.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap03.model.dto.KeeperRequest;
import org.example.session10_baitap03.model.dto.ProductRequest;
import org.example.session10_baitap03.model.entity.Product;
import org.example.session10_baitap03.model.entity.WarehouseKeeper;
import org.example.session10_baitap03.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest request) {
        log.info("Nhận request POST /api/products: {}", request);
        Product product = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PostMapping("/keepers")
    public ResponseEntity<WarehouseKeeper> createKeeper(@Valid @RequestBody KeeperRequest request) {
        log.info("Nhận request POST /api/keepers: {}", request);
        WarehouseKeeper keeper = productService.createKeeper(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(keeper);
    }
}