package org.example.session10_baitap03.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequest {
    @NotBlank(message = "Tên sản phẩm không được trống")
    private String name;

    @NotNull(message = "Số lượng không được null")
    @Min(value = 0, message = "Số lượng phải >= 0")
    private Long quantity;

    @NotBlank(message = "Mã SKU không được trống")
    private String sku;
}