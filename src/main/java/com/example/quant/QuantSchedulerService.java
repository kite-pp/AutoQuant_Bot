package com.example.quant;

import com.example.quant.bot.dto.StockBarDto;
import com.example.quant.bot.service.AlpacaClient;
import com.example.quant.bot.service.SmaCalculator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuantSchedulerService {

    private final AlpacaClient alpacaApiClient;
    private final TelegramNotifier telegramNotifier;
    private final SmaCalculator smaCalculator; // 이동평균선 계산기 (직접 구현 필요)

    // 매일 아침 6시 0분 0초 (한국 시간 기준) 실행
    @Scheduled(cron = "0 0 6 * * *", zone = "Asia/Seoul")
    public void runDailyQuant() {
        log.info("📊 일일 퀀트 분석 스케줄러 시작");
        try {
            // 1. Alpaca API에서 SPY 최근 100일 데이터 가져오기 (JSON -> DTO List)
            List<StockBarDto> bars = alpacaApiClient.getHistoricalBars("SPY", 100);

            // 2. 이동평균선 계산 (Pandas rolling.mean() 대체)
            double currentSma20 = smaCalculator.calculateSma(bars, 20, 0); // 오늘 기준 20일선
            double currentSma60 = smaCalculator.calculateSma(bars, 60, 0); // 오늘 기준 60일선

            double prevSma20 = smaCalculator.calculateSma(bars, 20, 1);    // 어제 기준 20일선
            double prevSma60 = smaCalculator.calculateSma(bars, 60, 1);    // 어제 기준 60일선

            // 3. 로직 판단
            StockBarDto latestBar = bars.get(bars.size() - 1);
            String message = String.format("📊 [SPY 데일리 퀀트 리포트]\n💵 종가: $%.2f\n\n", latestBar.getClose());

            if (currentSma20 > currentSma60 && prevSma20 <= prevSma60) {
                message += "🔴 [매수 신호 발생!] 골든크로스가 포착되었습니다.";
            } else if (currentSma20 < currentSma60 && prevSma20 >= prevSma60) {
                message += "🔵 [매도 신호 발생!] 데드크로스가 포착되었습니다.";
            } else {
                message += "⚪ [관망] 뚜렷한 크로스 신호가 없습니다.";
            }

            // 4. 텔레그램 전송
            telegramNotifier.sendMessage(message);

        } catch (Exception e) {
            log.error("퀀트 스케줄러 실행 중 에러 발생", e);
            telegramNotifier.sendMessage("🚨 퀀트 봇 에러 발생: " + e.getMessage());
        }
    }

    @Scheduled(cron = "0 0 6 * * *", zone = "Asia/Seoul")
    public void autoTradeService(){
        log.info("분석 스케줄러를 기반으로 거래를 시작합니다.");
        try{


        } catch(Exception e){
            log.error("트레이딩 오류. 에러 발생. 관리자에게 문의하세요.");
            telegramNotifier.sendMessage("퀀트 봇 거래 오류 발생 : " + e.getMessage());
        }
    }
}
