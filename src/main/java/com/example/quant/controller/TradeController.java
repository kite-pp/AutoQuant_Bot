package com.example.quant.controller;

import com.example.quant.TelegramNotifier;
import com.example.quant.bot.dto.OrderResponseDTO;
import com.example.quant.bot.service.TradeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/trade")
@RequiredArgsConstructor
public class TradeController {

    public final TradeService tradeService;
    private final TelegramNotifier telegramNotifier;

    //매수 주문
    @Operation(summary = "매수 주문", description = "시장가로 매수 주문을 실행합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "매수 주문 성공"),
            @ApiResponse(responseCode = "400", description = "매수 주문 실패")
    })
    @PostMapping("/buy")
    public ResponseEntity<OrderResponseDTO> doBuyOrder(
        @Parameter(description = "종목 코드", example = "AAPL")
        @RequestParam String symbol,
        @Parameter(description = "주문 수량", example = "1")
        @RequestParam int count){
        return ResponseEntity.ok(tradeService.doBuyOrder(symbol, count));
    }
    //매도 주문
    @Operation(summary="매도 주문", description = "시장가로 매도 주문을 실행합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "매도 주문 성공"),
            @ApiResponse(responseCode = "400", description = "매도 주문 실패")
    })
    @PostMapping("/sell")
    public ResponseEntity<OrderResponseDTO> doSellOrder(
    @Parameter(description="종목 코드", example="AAPL")
    @RequestParam String symbol,
    @Parameter(description = "주문 수량", example = "1")
    @RequestParam int count
    ){
        try {
            return ResponseEntity.ok(tradeService.doSellOrder(symbol, count));
        } catch (IllegalStateException e) {
            telegramNotifier.sendMessage("미체결 주식입니다. 체결 확인 후 매도하세요");
            OrderResponseDTO errorResponse = OrderResponseDTO.builder()
                    .message(e.getMessage())
                    .build();

            return ResponseEntity.badRequest().body(errorResponse);

        }
    }
}
