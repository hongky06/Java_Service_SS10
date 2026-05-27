package org.example.session10_baitap03.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap03.model.dto.InventoryRequest;
import org.example.session10_baitap03.model.entity.Product;
import org.example.session10_baitap03.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public ResponseEntity<String> importProduct(@Valid @RequestBody InventoryRequest request) {
        log.info("Nhận request POST /api/inventory/import: {}", request);
        inventoryService.importProduct(request);
        return ResponseEntity.ok("Nhập kho thành công");
    }

    @PostMapping("/export")
    public ResponseEntity<String> exportProduct(@Valid @RequestBody InventoryRequest request) {
        log.info("Nhận request POST /api/inventory/export: {}", request);
        inventoryService.exportProduct(request);
        return ResponseEntity.ok("Xuất kho thành công");
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> getLowStockProducts() {
        log.info("Nhận request GET /api/inventory/low-stock");
        List<Product> lowStock = inventoryService.getLowStockProducts();
        return ResponseEntity.ok(lowStock);
    }
}