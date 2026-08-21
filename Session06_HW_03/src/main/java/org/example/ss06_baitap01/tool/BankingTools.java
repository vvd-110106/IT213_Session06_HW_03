package org.example.ss06_baitap01.tool;

import org.example.ss06_baitap01.dto.TransferRequest;
import org.example.ss06_baitap01.dto.TransferResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankingTools {
    
    private static final Logger log = LoggerFactory.getLogger(BankingTools.class);

    // Giả lập số dư cố định là 10,000,000 VND
    private BigDecimal currentBalance = new BigDecimal("10000000");

    @Bean
    @Description("Công cụ thực hiện giao dịch chuyển khoản ngân hàng. Yêu cầu đầu vào bao gồm ID tài khoản nguồn, số tài khoản nhận, mã ngân hàng nhận và số tiền cần chuyển (phải >= 10000).")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            log.info("Đang gọi Tool: Xử lý yêu cầu chuyển khoản: {}", request);
            
            if (currentBalance.compareTo(request.amount()) >= 0) {
                currentBalance = currentBalance.subtract(request.amount());
                String transactionId = UUID.randomUUID().toString();
                log.info("Chuyển khoản thành công. Mã GD: {}. Số dư còn lại: {}", transactionId, currentBalance);
                return new TransferResponse(transactionId, "SUCCESS", "Giao dịch thành công");
            } else {
                log.warn("Chuyển khoản thất bại do thiếu tiền. Số dư hiện tại: {}, Yêu cầu chuyển: {}", currentBalance, request.amount());
                return new TransferResponse(null, "FAILED", "Số dư tài khoản không đủ để thực hiện giao dịch");
            }
        };
    }
}
