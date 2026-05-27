package org.example.session10_baitap03.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap03.model.dto.InventoryRequest;
import org.example.session10_baitap03.model.entity.Product;
import org.example.session10_baitap03.model.entity.WarehouseKeeper;
import org.example.session10_baitap03.repository.ProductRepository;
import org.example.session10_baitap03.repository.WarehouseKeeperRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public void importProduct(InventoryRequest request) {
        log.info("Nhập kho: sku={}, quantity={}, keeperId={}",
                request.getSku(), request.getQuantity(), request.getKeeperId());

        WarehouseKeeper keeper = keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy nhân viên kho với id={}", request.getKeeperId());
                    return new IllegalArgumentException("Nhân viên kho không tồn tại");
                });

        int updatedRows = productRepository.increaseQuantity(request.getSku(), request.getQuantity());
        if (updatedRows == 0) {
            log.warn("Không tìm thấy sản phẩm với SKU={}", request.getSku());
            throw new IllegalArgumentException("Sản phẩm không tồn tại với SKU: " + request.getSku());
        }
        log.info("Nhập kho thành công: sku={}, số lượng đã tăng {}", request.getSku(), request.getQuantity());
    }

    @Transactional
    public void exportProduct(InventoryRequest request) {
        log.info("Xuất kho: sku={}, quantity={}, keeperId={}",
                request.getSku(), request.getQuantity(), request.getKeeperId());
        WarehouseKeeper keeper = keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy nhân viên kho với id={}", request.getKeeperId());
                    return new IllegalArgumentException("Nhân viên kho không tồn tại");
                });

        int updatedRows = productRepository.decreaseQuantity(request.getSku(), request.getQuantity());
        if (updatedRows == 0) {
            Product product = productRepository.findBySku(request.getSku()).orElse(null);
            if (product == null) {
                log.warn("Xuất kho thất bại: Không tìm thấy sản phẩm với SKU={}", request.getSku());
                throw new IllegalArgumentException("Sản phẩm không tồn tại");
            } else {
                log.warn("Xuất kho thất bại: Số lượng tồn kho không đủ. sku={}, yêu cầu={}, tồn={}",
                        request.getSku(), request.getQuantity(), product.getQuantity());
                throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
            }
        }
        log.info("Xuất kho thành công: sku={}, số lượng đã giảm {}", request.getSku(), request.getQuantity());
    }

    @Transactional(readOnly = true)
    public List<Product> getLowStockProducts() {
        log.info("Kiểm kê kho: tìm sản phẩm có quantity < 5");
        List<Product> lowStock = productRepository.findByQuantityLessThan(5L);
        log.info("Tìm thấy {} sản phẩm sắp hết hàng", lowStock.size());
        return lowStock;
    }
}