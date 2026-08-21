package org.example.ss06_baitap01.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record TransferRequest(
        @NotBlank(message = "ID tài khoản nguồn không được để trống")
        String senderAccountId,

        @NotBlank(message = "Số tài khoản nhận không được để trống")
        String receiverAccountNumber,

        @NotBlank(message = "Mã ngân hàng không được để trống")
        @Pattern(regexp = "^(VCB|TCB|MB|BIDV|CTG)$", message = "Mã ngân hàng không hợp lệ")
        String bankCode,

        @NotNull(message = "Số tiền không được để trống")
        @DecimalMin(value = "10000.0", message = "Số tiền chuyển khoản phải lớn hơn hoặc bằng 10,000 VND")
        BigDecimal amount,

        String description
) {
}
