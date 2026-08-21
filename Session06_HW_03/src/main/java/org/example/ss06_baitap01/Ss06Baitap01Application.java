package org.example.ss06_baitap01;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class Ss06Baitap01Application {

    private static final Logger log = LoggerFactory.getLogger(Ss06Baitap01Application.class);

    public static void main(String[] args) {
        SpringApplication.run(Ss06Baitap01Application.class, args);
    }

    @Bean
    public CommandLineRunner verifyAiToolRegistration(ApplicationContext ctx) {
        return args -> {
            boolean hasBankTool = ctx.containsBean("bankTransferTool");
            log.info("--- KIỂM TRA ĐĂNG KÝ SPRING AI TOOL ---");
            if (hasBankTool) {
                log.info("Bean 'bankTransferTool' ĐÃ ĐƯỢC ĐĂNG KÝ THÀNH CÔNG vào Spring Context.");
            } else {
                log.warn("Bean 'bankTransferTool' KHÔNG TÌM THẤY!");
            }
            log.info("---------------------------------------");
        };
    }
}
