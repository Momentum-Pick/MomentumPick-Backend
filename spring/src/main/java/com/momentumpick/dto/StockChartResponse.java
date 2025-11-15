package com.momentumpick.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockChartResponse {

	private String ticker;                         // e.g. "005930"
	private List<StockChartPointDto> chart;        // 캔들 리스트
}
