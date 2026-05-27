package org.example.session10_baitap04.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreatePromotionRequest {
    @NotBlank(message = "Mã code không được trống")
    private String code;

    @NotNull(message = "Phần trăm giảm không được null")
    @Min(value = 1, message = "Phần trăm giảm phải từ 1 đến 100")
    @Max(value = 100, message = "Phần trăm giảm phải từ 1 đến 100")
    private Integer discountPercent;

    @NotNull(message = "Trạng thái kích hoạt không được null")
    private Boolean isActive;
}