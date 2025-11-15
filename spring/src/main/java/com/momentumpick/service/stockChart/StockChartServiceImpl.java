package com.momentumpick.service.stockChart;

import java.util.List;

import org.springframework.stereotype.Service;

import com.momentumpick.dto.StockChartPointDto;
import com.momentumpick.dto.StockChartResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockChartServiceImpl implements StockChartService {

	private final StockChartApiService stockChartApiService;

	@Override
	public List<StockChartPointDto> getStockChart(String ticker) {
		List<StockChartPointDto> response = stockChartApiService.getStockChart(ticker);

		if (response == null) {
			throw new RuntimeException("FastAPI에서 차트 데이터를 가져오지 못했습니다.");
		}

		return response; // 그냥 그대로 반환
	}
}
