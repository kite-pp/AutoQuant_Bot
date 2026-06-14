package com.example.quant.bot.service;

import com.example.quant.bot.dto.OrderRequestDTO;
import com.example.quant.bot.dto.OrderResponseDTO;
import com.sun.nio.sctp.IllegalReceiveException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TradeService {
    private final AlpacaClient alpacaClient;

    public OrderResponseDTO doBuyOrder(String symbol, int count){
        OrderRequestDTO request = OrderRequestDTO.builder()
                .symbol(symbol)
                .qty(String.valueOf(count))
                .side("buy")
                .type("market")
                .timeInForce("day")
                .build();
        return alpacaClient.placeOrder(request);
    }

    public OrderResponseDTO doSellOrder(String symbol, int count){
        if(alpacaClient.hasOpenOrder(String.valueOf(symbol))){
            throw new IllegalReceiveException(symbol + "미체결 주문이 존재합니다. 체결 후 매도하시길 바랍니다.");
        }
        OrderRequestDTO request = OrderRequestDTO.builder()
                .symbol(symbol)
                .qty(String.valueOf(count))
                .side("sell")
                .type("market")
                .timeInForce("day")
                .build();
        return alpacaClient.placeOrder(request);
    }

}
