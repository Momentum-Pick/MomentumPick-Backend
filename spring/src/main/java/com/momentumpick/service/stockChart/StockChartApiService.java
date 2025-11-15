package com.momentumpick.service.stockChart;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import com.momentumpick.dto.StockChartPointDto;
import com.momentumpick.dto.StockChartResponse;

@Service
public class StockChartApiService {

	// application.yml 등에 설정해 두면 좋고, 없으면 기본값으로 fastapi:8000 사용
	@Value("${external.fastapi.base-url:http://fastapi:8000}")
	private String fastapiBaseUrl;

	@Autowired
	private RestTemplate restTemplate;

	/**
	 * FastAPI 의 GET /api/stock-chart?ticker=005930 호출
	 * 응답은 List<StockChartPointDto> (JSON 배열)
	 */
	public List<StockChartPointDto> getStockChart(String ticker) {
		// 혹시 모를 한글/특수문자 대비해서 URL 인코딩
		String encodedTicker = UriUtils.encode(ticker, StandardCharsets.UTF_8);
		String url = fastapiBaseUrl + "/api/stock-chart?ticker=" + encodedTicker;

		try {
			ResponseEntity<List<StockChartPointDto>> response =
				restTemplate.exchange(
					url,
					HttpMethod.GET,
					null, // HttpEntity (헤더 필요 없으면 null)
					new ParameterizedTypeReference<List<StockChartPointDto>>() {}
				);

			return response.getBody(); // JSON 배열 → List<StockChartPointDto>

		} catch (HttpStatusCodeException ex) {
			// FastAPI에서 4xx / 5xx 응답 시 여기로 들어옴
			System.out.println("FastAPI 호출 오류: " + ex.getStatusCode() + " - " + ex.getResponseBodyAsString());
			throw ex; // 그대로 던지거나, 커스텀 예외로 감싸도 됨
		} catch (Exception e) {
			System.out.println("FastAPI 호출 중 일반 예외: " + e.getMessage());
			throw new RuntimeException("FastAPI 차트 호출 실패", e);
		}
	}
}
