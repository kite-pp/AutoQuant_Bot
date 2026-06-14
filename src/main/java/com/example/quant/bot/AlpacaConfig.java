package com.example.quant.bot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class AlpacaConfig {

    @Value("${alpaca.api.key-id}")
    private String keyId;

    @Value("${alpaca.api.secret-key}")
    private String secretKey;

    @Value("${alpaca.api.market-data-url")
    private String baseUrl;

    @Bean
    public RestClient alpacaRestClient() {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("APCA-API-KEY-ID", keyId)
                .defaultHeader("APCA-API-SECRET-KEY", secretKey)
                .defaultHeader("accept", "application/json")
                .build();
    }
}