package com.example.quant.bot.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class AlpacaBarResponse {
    private List<StockBarDto> bars;
    private String symbol;
    private String nextPageToken;
}
