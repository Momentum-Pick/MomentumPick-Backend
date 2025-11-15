package com.momentumpick.service.stockFinancials;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.momentumpick.dto.StockFinancialsDto;

@Service
public class StockFinancialsApiService {

	@Value("${external.fastapi.base-url:http://fastapi:8000}")
	private String fastapiBaseUrl;

	@Autowired
	private RestTemplate restTemplate;


	 // FastAPI GET /api/stock-financials/{tickerId} 호출
	public StockFinancialsDto getStockFinancials(String tickerId) {
		String url = fastapiBaseUrl + "/api/stock-financials?ticker=" + tickerId;

		try {
			return restTemplate.getForObject(url, StockFinancialsDto.class);
		} catch (HttpStatusCodeException ex) {
			System.out.println("FastAPI 재무정보 오류: " + ex.getStatusCode()
				+ " - " + ex.getResponseBodyAsString());
			throw ex;
		} catch (Exception e) {
			System.out.println("FastAPI 재무정보 일반 예외: " + e.getMessage());
			throw new RuntimeException("FastAPI 재무 정보 호출 실패", e);
		}
	}
}
