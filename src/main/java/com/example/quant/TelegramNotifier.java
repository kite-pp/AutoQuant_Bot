package com.example.quant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class TelegramNotifier {
    @Value("${telegram.bot.token}")
    private String token;

    @Value("${telegram.chat.id}")
    private String chatId;

    public void sendMessage(String text){
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://api.telegram.org/bot" + token + "/sendMessage";

        Map<String,String> payload = new HashMap<>();
        payload.put("chat_id", chatId);
        payload.put("text", text);

        restTemplate.postForObject(url,payload,String.class);
    }
}
