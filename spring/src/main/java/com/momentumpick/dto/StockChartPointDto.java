package com.momentumpick.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockChartPointDto {

	private String date;   // "2025-10-27"

	@JsonProperty("시가")
	private double open;

	@JsonProperty("고가")
	private double high;

	@JsonProperty("저가")
	private double low;

	@JsonProperty("종가")
	private double close;

	@JsonProperty("거래량")
	private long volume;

	@JsonProperty("MA5")
	private double ma5;

	@JsonProperty("MA20")
	private double ma20;

	@JsonProperty("BB_Upper")
	private double bbUpper;

	@JsonProperty("BB_Mid")
	private double bbMid;

	@JsonProperty("BB_Lower")
	private double bbLower;
}
