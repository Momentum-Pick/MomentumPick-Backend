package com.momentumpick.service.stockFinancials;

import com.momentumpick.dto.StockFinancialsDto;

public interface StockFinancialsService {
	StockFinancialsDto getStockFinancials(String tickerId);
}
