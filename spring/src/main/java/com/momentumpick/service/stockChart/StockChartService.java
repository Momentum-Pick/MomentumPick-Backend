package com.momentumpick.service.stockChart;

import java.util.List;

import com.momentumpick.dto.StockChartPointDto;

public interface StockChartService {
	List<StockChartPointDto> getStockChart(String ticker);
}
