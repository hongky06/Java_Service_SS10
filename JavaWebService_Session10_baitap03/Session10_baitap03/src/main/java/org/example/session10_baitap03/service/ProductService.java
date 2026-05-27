package org.example.session10_baitap03.service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap03.model.dto.KeeperRequest;
import org.example.session10_baitap03.model.dto.ProductRequest;
import org.example.session10_baitap03.model.entity.Product;
import org.example.session10_baitap03.model.entity.WarehouseKeeper;
import org.example.session10_baitap03.repository.ProductRepository;
import org.example.session10_baitap03.repository.WarehouseKeeperRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public Product createProduct(ProductRequest request) {
        log.info("Yêu cầu tạo sản phẩm mới: name={}, sku={}, quantity={}",
                request.getName(), request.getSku(), request.getQuantity());
        if (productRepository.findBySku(request.getSku()).isPresent()) {
            log.warn("Sản phẩm với SKU {} đã tồn tại", request.getSku());
            throw new IllegalArgumentException("Mã SKU đã tồn tại");
        }
        Product product = Product.builder()
                .name(request.getName())
                .sku(request.getSku())
                .quantity(request.getQuantity())
                .build();
        Product saved = productRepository.save(product);
        log.info("Đã tạo sản phẩm mới: id={}, sku={}", saved.getId(), saved.getSku());
        return saved;
    }

    @Transactional
    public WarehouseKeeper createKeeper(KeeperRequest request) {
        log.info("Yêu cầu tạo nhân viên kho: fullName={}, staffCode={}",
                request.getFullName(), request.getStaffCode());
        if (keeperRepository.findByStaffCode(request.getStaffCode()).isPresent()) {
            log.warn("Nhân viên kho với staffCode {} đã tồn tại", request.getStaffCode());
            throw new IllegalArgumentException("Mã nhân viên đã tồn tại");
        }
        WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();
        WarehouseKeeper saved = keeperRepository.save(keeper);
        log.info("Đã tạo nhân viên kho: id={}, staffCode={}", saved.getId(), saved.getStaffCode());
        return saved;
    }
}