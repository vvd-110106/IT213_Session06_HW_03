package org.example.ss06_baitap01.dto;

public record TransferResponse(
        String transactionId,
        String status,
        String message
) {
}
