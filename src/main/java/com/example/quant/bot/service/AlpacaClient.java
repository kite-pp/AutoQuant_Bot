package com.example.quant.bot.service;
import com.example.quant.bot.dto.AlpacaBarResponse;
import com.example.quant.bot.dto.OrderRequestDTO;
import com.example.quant.bot.dto.OrderResponseDTO;
import com.example.quant.bot.dto.StockBarDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AlpacaClient {

    private final RestClient alpacaRestClient;

    public List<StockBarDto> getHistoricalBars(String symbol, int daysAgo) {
        ZonedDateTime startDateTime = ZonedDateTime.now(ZoneOffset.UTC).minusDays(daysAgo);
        String startIso = startDateTime.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

        // 절대 주소를 사용하여 안전하게 호출합니다.
        String targetUrl = "https://data.alpaca.markets/v2/stocks/{symbol}/bars?timeframe=1Day&start={start}&feed=iex";

        try{
            return alpacaRestClient.get()
                    .uri(targetUrl, symbol, startIso)
                    .retrieve()
                    .body(AlpacaBarResponse.class)
                    .getBars();
        } catch (Exception e){
            System.out.println("Exception in AlpacaClient getHistoricalBars");
        }

        return Collections.emptyList();
    }

    public OrderResponseDTO placeOrder(OrderRequestDTO reqDTO) {
        String url = "https://paper-api.alpaca.markets/v2/orders";
        try {
            return alpacaRestClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(reqDTO)
                    .retrieve()
                    .body(OrderResponseDTO.class);
        } catch (Exception e) {
            System.out.println("Exception in AlpacaClient placeOrder" + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // 유효한 주문인가?
    public boolean hasOpenOrder(String symbol) {
        String url = "https://paper-api.alpaca.markets/v2/orders?status=open&symbols={symbol}";

        try {
            List orders = alpacaRestClient.get()
                    .uri(url, symbol)
                    .retrieve()
                    .body(List.class);

            return orders != null && !orders.isEmpty();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}