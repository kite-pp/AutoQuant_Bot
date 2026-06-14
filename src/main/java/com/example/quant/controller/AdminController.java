package com.example.quant.controller;

import com.example.quant.TelegramNotifier;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final TelegramNotifier telegramNotifier;

    @PostMapping("/message")
    public String sendMessage(
            @RequestBody MessageRequest request
            ){
        telegramNotifier.sendMessage("운영자 수동 알림 \n" + request.text());
        return "메시지 전송 성공";
    }
    public record MessageRequest(String text){}
}
