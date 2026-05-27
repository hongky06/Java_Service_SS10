package org.example.session10_baitap03.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryRequest {
    @NotBlank(message = "Mã SKU không được trống")
    private String sku;

    @NotNull(message = "Số lượng không được null")
    @Min(value = 1, message = "Số lượng phải > 0")
    private Long quantity;

    @NotNull(message = "Mã nhân viên kho không được null")
    private Long keeperId;
}