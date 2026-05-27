package org.example.session10_baitap02.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotNull(message = "orderId không được null")
    private Long orderId;

    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "amount không được null")
    @Min(value = 1, message = "Số tiền thanh toán phải > 0")
    private Double amount;
}