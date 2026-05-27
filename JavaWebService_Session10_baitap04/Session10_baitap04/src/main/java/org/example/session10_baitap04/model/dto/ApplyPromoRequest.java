package org.example.session10_baitap04.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromoRequest {
    @NotNull(message = "ID đơn hàng không được null")
    private Long orderId;

    @NotBlank(message = "Mã khuyến mãi không được trống")
    private String promoCode;
}