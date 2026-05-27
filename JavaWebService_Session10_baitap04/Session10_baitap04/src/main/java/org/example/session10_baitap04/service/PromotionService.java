package org.example.session10_baitap04.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap04.exception.BusinessException;
import org.example.session10_baitap04.model.dto.ApplyPromoRequest;
import org.example.session10_baitap04.model.dto.CreatePromotionRequest;
import org.example.session10_baitap04.model.entity.Order;
import org.example.session10_baitap04.model.entity.Promotion;
import org.example.session10_baitap04.repository.OrderRepository;
import org.example.session10_baitap04.repository.PromotionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Promotion createPromotion(CreatePromotionRequest request) {
        log.info("Tạo mới mã khuyến mãi: code={}, discount={}%, active={}",
                request.getCode(), request.getDiscountPercent(), request.getIsActive());

        // Kiểm tra trùng code
        if (promotionRepository.findByCode(request.getCode()).isPresent()) {
            log.warn("Mã khuyến mãi {} đã tồn tại", request.getCode());
            throw new BusinessException("PROMO_DUPLICATE", "Mã code đã tồn tại trong hệ thống");
        }

        Promotion promo = Promotion.builder()
                .code(request.getCode())
                .discountPercent(request.getDiscountPercent())
                .isActive(request.getIsActive())
                .build();
        Promotion saved = promotionRepository.save(promo);
        log.info("Đã tạo mã khuyến mãi id={}, code={}", saved.getId(), saved.getCode());
        return saved;
    }

    @Transactional
    public Order applyPromotion(ApplyPromoRequest request) {
        log.info("Áp dụng mã khuyến mãi cho đơn hàng: orderId={}, promoCode={}",
                request.getOrderId(), request.getPromoCode());

        // *** Bẫy dữ liệu: kiểm tra mã giả lập ***
        if ("EXPIRED".equalsIgnoreCase(request.getPromoCode())) {
            log.warn("Phát hiện mã EXPIRED giả lập");
            throw new BusinessException("PROMO_EXPIRED", "Mã khuyến mãi đã hết hạn hoặc không còn hiệu lực");
        }
        if ("CRASH".equalsIgnoreCase(request.getPromoCode())) {
            log.error("Phát hiện mã CRASH giả lập - ném NullPointerException");
            throw new NullPointerException("Giả lập lỗi hệ thống nghiêm trọng");
        }

        // Tìm đơn hàng
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> {
                    log.warn("Đơn hàng không tồn tại: orderId={}", request.getOrderId());
                    return new BusinessException("ORDER_NOT_FOUND", "Đơn hàng không tồn tại");
                });

        // Tìm mã khuyến mãi
        Promotion promo = promotionRepository.findByCode(request.getPromoCode())
                .orElseThrow(() -> {
                    log.warn("Mã khuyến mãi không tồn tại: code={}", request.getPromoCode());
                    return new BusinessException("PROMO_NOT_FOUND", "Mã khuyến mãi không hợp lệ");
                });

        // Kiểm tra trạng thái kích hoạt
        if (!promo.getIsActive()) {
            log.warn("Mã khuyến mãi {} đã bị vô hiệu hóa", promo.getCode());
            throw new BusinessException("PROMO_INACTIVE", "Mã khuyến mãi đã bị vô hiệu hóa");
        }

        // Tính toán giảm giá
        double discountAmount = order.getTotalAmount() * promo.getDiscountPercent() / 100.0;
        double finalAmount = order.getTotalAmount() - discountAmount;

        // Cập nhật đơn hàng
        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);
        Order savedOrder = orderRepository.save(order);

        log.info("Áp dụng mã thành công: orderId={}, discount={}%, discountAmount={}, finalAmount={}",
                savedOrder.getId(), promo.getDiscountPercent(), discountAmount, finalAmount);
        return savedOrder;
    }
}