package com.momentumpick.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.momentumpick.apiPayload.ApiResponse;
import com.momentumpick.apiPayload.code.status.ErrorStatus;
import com.momentumpick.apiPayload.exception.handler.DBHandler;
import com.momentumpick.dto.StockChartPointDto;
import com.momentumpick.service.stockChart.StockChartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class StockChartController {

	private final StockChartService stockChartService;

	/**
	 * 예: GET /api/stock-chart?ticker=005930
	 * 반환: ApiResponse<List<StockChartPointDto>>
	 */
	@GetMapping("/api/stock-chart")
	public ApiResponse<List<StockChartPointDto>> getStockChart(@RequestParam String ticker) {
		try {
			List<StockChartPointDto> chart = stockChartService.getStockChart(ticker);
			return ApiResponse.onSuccess(chart);
		} catch (Exception e) {
			System.out.println("e = " + e);
			// 공통 예외 처리 방식에 맞게 DBHandler 사용
			throw new DBHandler(ErrorStatus.DB_EXCEPTION);
		}
	}
}
