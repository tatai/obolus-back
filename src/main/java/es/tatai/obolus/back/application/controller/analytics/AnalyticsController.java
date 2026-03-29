package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.domain.use_case.analytics.GetCategoryMonthlyTotalsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@RestController
public class AnalyticsController {

	private final GetCategoryMonthlyTotalsUseCase getCategoryMonthlyTotalsUseCase;
	private final CategoryMonthlyTotalResponseMapper categoryMonthlyTotalResponseMapper;

	@GetMapping("/analytics/category-monthly-totals")
	public ResponseEntity<CategoryMonthlyTotalsResponse> categoryMonthlyTotals(
		@RequestParam(name = "fromDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
		@RequestParam(name = "toDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate
	) {
		return ResponseEntity.ok(
			new CategoryMonthlyTotalsResponse(
				this.getCategoryMonthlyTotalsUseCase.execute(fromDate, toDate).stream()
					.map(this.categoryMonthlyTotalResponseMapper::map)
					.toList()
			)
		);
	}

}
