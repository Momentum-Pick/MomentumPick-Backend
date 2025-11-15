package com.momentumpick.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
	 * 예: GET /api/stock-chart/005930
	 * 반환: ApiResponse<List<StockChartPointDto>>
	 */
	@GetMapping("/api/stock-chart/{tickerId}")
	public ApiResponse<List<StockChartPointDto>> getStockChart(@PathVariable String tickerId) {
		try {
			List<StockChartPointDto> chart = stockChartService.getStockChart(tickerId);
			return ApiResponse.onSuccess(chart);
		} catch (Exception e) {
			System.out.println("e = " + e);
			throw new DBHandler(ErrorStatus.DB_EXCEPTION);
		}
	}
}
