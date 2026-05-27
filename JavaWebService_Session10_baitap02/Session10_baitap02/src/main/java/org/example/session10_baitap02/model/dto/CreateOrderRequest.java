package org.example.session10_baitap02.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderRequest {
    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "totalAmount không được null")
    @Min(value = 0, message = "Tổng tiền phải >= 0")
    private Double totalAmount;
}