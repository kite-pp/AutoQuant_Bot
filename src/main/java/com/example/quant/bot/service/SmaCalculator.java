package com.example.quant.bot.service;

import com.example.quant.bot.dto.StockBarDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SmaCalculator {

    /**
     * 지정한 기간의 단순 이동평균선(SMA)을 계산합니다.
     *
     * @param bars       알파카에서 가져온 주가 데이터 전체 리스트 (오래된 날짜 -> 최신 날짜 순)
     * @param windowSize 며칠 선을 구할 것인가 (예: 20일선이면 20, 60일선이면 60)
     * @param offset     며칠 전을 기준으로 할 것인가 (0: 가장 최근 장 마감 기준, 1: 하루 전 기준)
     * @return 계산된 이동평균 가격
     */
    public double calculateSma(List<StockBarDto> bars, int windowSize, int offset) {

        // 1. 데이터 개수 방어 로직 (데이터가 모자라면 계산 불가)
        if (bars == null || bars.size() < windowSize + offset) {
            throw new IllegalArgumentException(
                    String.format("데이터가 부족합니다. (필요: %d, 현재: %d)", windowSize + offset, bars == null ? 0 : bars.size())
            );
        }

        // 2. 창문(Window) 자르기
        // 예: 전체 100개 중 20일선(offset=0) -> 인덱스 80부터 100까지 자름
        int startIndex = bars.size() - windowSize - offset;
        int endIndex = bars.size() - offset;

        List<StockBarDto> targetWindow = bars.subList(startIndex, endIndex);

        // 3. 자바 Stream을 이용해 우아하게 평균 계산하기
        return targetWindow.stream()
                .mapToDouble(StockBarDto::getClose) // 종가(Close)만 쏙쏙 뽑아냄
                .average()                          // 뽑아낸 값들의 평균을 구함
                .orElse(0.0);                       // 혹시라도 비어있다면 0.0 반환
    }
}