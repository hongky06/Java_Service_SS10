package org.example.session10_baitap03.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class KeeperRequest {
    @NotBlank(message = "Họ tên không được trống")
    private String fullName;

    @NotBlank(message = "Mã nhân viên không được trống")
    private String staffCode;
}