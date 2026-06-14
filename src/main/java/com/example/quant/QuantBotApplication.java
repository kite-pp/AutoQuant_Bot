package com.example.quant;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class QuantBotApplication {

    public static void main(String[] args) {

        SpringApplication.run(QuantBotApplication.class, args);
    }
    @Bean
    @Profile("!test")
    public CommandLineRunner testRunner(QuantSchedulerService quantSchedulerService) {
        return args -> {
            System.out.println("===========================================");
            System.out.println(" [test] 서버 가동 완료. 퀀트 스케줄러 강제 1회실행중...");
            System.out.println("===========================================");

            quantSchedulerService.runDailyQuant();
        };
    }
}
