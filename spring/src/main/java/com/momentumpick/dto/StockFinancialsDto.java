package com.momentumpick.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockFinancialsDto {

	@JsonProperty("BPS")
	private double bps;

	@JsonProperty("PER")
	private double per;

	@JsonProperty("PBR")
	private double pbr;

	@JsonProperty("EPS")
	private double eps;

	@JsonProperty("DIV")
	private double div;

	@JsonProperty("DPS")
	private double dps;

	@JsonProperty("ROE")
	private double roe;
}
