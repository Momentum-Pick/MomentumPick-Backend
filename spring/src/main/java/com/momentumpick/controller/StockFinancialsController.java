package com.momentumpick.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.momentumpick.apiPayload.ApiResponse;
import com.momentumpick.apiPayload.code.status.ErrorStatus;
import com.momentumpick.apiPayload.exception.handler.DBHandler;
import com.momentumpick.dto.StockFinancialsDto;
import com.momentumpick.service.stockFinancials.StockFinancialsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class StockFinancialsController {

	private final StockFinancialsService stockFinancialsService;

	@GetMapping("/api/stock-financials/{tickerId}")
	public ApiResponse<StockFinancialsDto> getStockFinancials(@PathVariable String tickerId) {
		try {
			StockFinancialsDto dto = stockFinancialsService.getStockFinancials(tickerId);
			return ApiResponse.onSuccess(dto);
		} catch (Exception e) {
			System.out.println("재무정보 조회 오류 = " + e);
			throw new DBHandler(ErrorStatus.DB_EXCEPTION);
		}
	}
}
