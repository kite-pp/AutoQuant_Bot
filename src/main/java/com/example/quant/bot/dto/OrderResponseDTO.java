package com.example.quant.bot.dto;

import lombok.Builder;
import lombok.Getter;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@Getter
@Builder
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class OrderResponseDTO {
    private String symbol;
    private String id;
    private String qty;
    private String side; // buy or sell
    private String type; // market or limit
    private String status; // accepted or failed
    private String createdAt;
    private String message;
}
