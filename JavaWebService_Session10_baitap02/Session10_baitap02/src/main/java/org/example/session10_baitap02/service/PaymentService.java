package org.example.session10_baitap02.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_baitap02.model.dto.CreateAccountRequest;
import org.example.session10_baitap02.model.dto.CreateOrderRequest;
import org.example.session10_baitap02.model.dto.PaymentRequest;
import org.example.session10_baitap02.model.entity.Order;
import org.example.session10_baitap02.model.entity.User;
import org.example.session10_baitap02.model.entity.UserAccount;
import org.example.session10_baitap02.reposity.OrderRepository;
import org.example.session10_baitap02.reposity.UserAccountRepository;
import org.example.session10_baitap02.reposity.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public UserAccount createAccount(CreateAccountRequest request) {
        log.info("Yêu cầu tạo tài khoản: userId={}, balance={}", request.getUserId(), request.getBalance());
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy người dùng với userId={}", request.getUserId());
                    return new RuntimeException("Người dùng không tồn tại");
                });

        if (accountRepository.findByUserId(user.getId()).isPresent()) {
            log.warn("Người dùng {} đã có tài khoản", user.getId());
            throw new RuntimeException("Tài khoản đã tồn tại cho người dùng này");
        }

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();
        UserAccount saved = accountRepository.save(account);
        log.info("Tạo tài khoản thành công cho userId={}, balance={}", user.getId(), saved.getBalance());
        return saved;
    }

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        log.info("Yêu cầu tạo đơn hàng: userId={}, totalAmount={}", request.getUserId(), request.getTotalAmount());

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy người dùng với userId={}", request.getUserId());
                    return new RuntimeException("Người dùng không tồn tại");
                });

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();
        Order saved = orderRepository.save(order);
        log.info("Đơn hàng được tạo: orderId={}, userId={}, totalAmount={}, status={}",
                saved.getId(), user.getId(), saved.getTotalAmount(), saved.getStatus());
        return saved;
    }

    @Transactional
    public Order processPayment(PaymentRequest request) {
        log.info("Bắt đầu xử lý thanh toán: orderId={}, userId={}, amount={}",
                request.getOrderId(), request.getUserId(), request.getAmount());

        if (request.getAmount() == 9999) {
            log.error("Phát hiện amount=9999, giả lập lỗi hệ thống (đứt kết nối DB)");
            throw new RuntimeException("Đứt kết nối DB");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Thanh toán thất bại: Không tìm thấy người dùng với userId={}", request.getUserId());
                    return new RuntimeException("Người dùng không tồn tại");
                });

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> {
                    log.warn("Thanh toán thất bại: Không tìm thấy đơn hàng với orderId={}", request.getOrderId());
                    return new RuntimeException("Đơn hàng không tồn tại");
                });

        if (!order.getUser().getId().equals(user.getId())) {
            log.warn("Thanh toán thất bại: Đơn hàng {} không thuộc về người dùng {}", order.getId(), user.getId());
            throw new RuntimeException("Đơn hàng không thuộc về người dùng này");
        }

        if ("PAID".equals(order.getStatus())) {
            log.warn("Thanh toán thất bại: Đơn hàng {} đã được thanh toán", order.getId());
            throw new RuntimeException("Đơn hàng đã được thanh toán trước đó");
        }
        UserAccount account = accountRepository.findByUserId(user.getId())
                .orElseThrow(() -> {
                    log.warn("Thanh toán thất bại: Người dùng {} chưa có tài khoản", user.getId());
                    return new RuntimeException("Người dùng chưa có tài khoản thanh toán");
                });

        if (account.getBalance() < request.getAmount()) {
            log.warn("Thanh toán thất bại: Số dư không đủ. userId={}, balance={}, amount={}",
                    user.getId(), account.getBalance(), request.getAmount());
            throw new RuntimeException("Số dư không đủ để thanh toán");
        }

        account.setBalance(account.getBalance() - request.getAmount());
        order.setStatus("PAID");
        accountRepository.save(account);
        orderRepository.save(order);

        log.info("Thanh toán thành công: orderId={}, userId={}, amount={}, số dư còn lại={}",
                order.getId(), user.getId(), request.getAmount(), account.getBalance());
        return order;
    }
}