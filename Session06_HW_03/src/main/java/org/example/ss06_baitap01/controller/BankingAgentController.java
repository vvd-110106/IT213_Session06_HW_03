package org.example.ss06_baitap01.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder chatClientBuilder) {
        // Cấu hình ChatClient mặc định
        this.chatClient = chatClientBuilder
                .defaultSystem("Bạn là trợ lý ảo ngân hàng thông minh RikkeiPay. Nhiệm vụ của bạn là hỗ trợ người dùng thực hiện các giao dịch chuyển tiền. Khi người dùng yêu cầu chuyển tiền, hãy sử dụng công cụ bankTransferTool để thực hiện.")
                .build();
    }

    @GetMapping("/chat")
    public Map<String, String> chat(@RequestParam String prompt) {
        // Gọi LLM kèm theo function calling bankTransferTool
        String responseContent = chatClient.prompt()
                .user(prompt)
                .functions("bankTransferTool")
                .call()
                .content();

        return Map.of(
                "request", prompt,
                "reply", responseContent != null ? responseContent : "Không có phản hồi từ LLM"
        );
    }
}
