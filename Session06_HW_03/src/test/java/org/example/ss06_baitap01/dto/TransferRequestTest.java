package org.example.ss06_baitap01.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TransferRequestTest {

    private static Validator validator;

    @BeforeAll
    public static void setUp() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            validator = factory.getValidator();
        }
    }

    @Test
    public void testValidTransferRequest() {
        TransferRequest request = new TransferRequest(
                "USER123",
                "0987654321",
                "VCB",
                new BigDecimal("50000"),
                "Chuyen tien mua hang"
        );

        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty(), "Request hợp lệ không nên có lỗi validation");
    }

    @Test
    public void testInvalidTransferRequest() {
        // Giả lập request không hợp lệ (số tiền < 10000, bank code không hợp lệ, thiếu tài khoản nhận)
        TransferRequest request = new TransferRequest(
                "USER123",
                "",
                "INVALID_BANK",
                new BigDecimal("5000"),
                "Chuyen tien"
        );

        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);

        System.out.println("--- LOG KẾT QUẢ VALIDATION ---");
        System.out.println("Số lỗi tìm thấy: " + violations.size());
        for (ConstraintViolation<TransferRequest> violation : violations) {
            System.out.println("- Lỗi ở thuộc tính '" + violation.getPropertyPath() + "': " + violation.getMessage());
        }
        System.out.println("------------------------------");

        assertFalse(violations.isEmpty(), "Request không hợp lệ phải bị chặn");
    }
}
