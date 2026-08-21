package org.example.ss06_baitap01;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.example.ss06_baitap01.dto.TransferRequest;

import java.math.BigDecimal;
import java.util.Set;

public class Demo {
    public static void main(String[] args) {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();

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
        }
    }
}
