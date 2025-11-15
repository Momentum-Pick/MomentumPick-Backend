package com.momentumpick.service.stockFinancials;

import org.springframework.stereotype.Service;

import com.momentumpick.dto.StockFinancialsDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockFinancialsServiceImpl implements StockFinancialsService {

	private final StockFinancialsApiService stockFinancialsApiService;

	@Override
	public StockFinancialsDto getStockFinancials(String tickerId) {
		StockFinancialsDto dto = stockFinancialsApiService.getStockFinancials(tickerId);

		if (dto == null) {
			throw new RuntimeException("FastAPI에서 재무 정보를 가져오지 못했습니다.");
		}

		// 필요하면 여기서 가공/검증 추가
		return dto;
	}
}
