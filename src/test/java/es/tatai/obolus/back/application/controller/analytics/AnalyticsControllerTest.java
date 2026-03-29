package es.tatai.obolus.back.application.controller.analytics;

import es.tatai.obolus.back.domain.model.CategoryMonthlyTotal;
import es.tatai.obolus.back.domain.model.CategoryMonthlyTotalBuilder;
import es.tatai.obolus.back.domain.use_case.analytics.GetCategoryMonthlyTotalsUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnalyticsControllerTest {

	@InjectMocks
	private AnalyticsController controller;

	@Mock
	private GetCategoryMonthlyTotalsUseCase getCategoryMonthlyTotalsUseCase;

	@Mock
	private CategoryMonthlyTotalResponseMapper categoryMonthlyTotalResponseMapper;

	@Test
	void given_date_range_then_request_totals() {
		this.controller.categoryMonthlyTotals(LocalDate.of(2024, 3, 1), LocalDate.of(2025, 3, 1));

		verify(this.getCategoryMonthlyTotalsUseCase).execute(LocalDate.of(2024, 3, 1), LocalDate.of(2025, 3, 1));
	}

	@Test
	void given_totals_then_map_each_one() {
		when(this.getCategoryMonthlyTotalsUseCase.execute(any(), any()))
			.thenReturn(Arrays.asList(
				new CategoryMonthlyTotalBuilder().build(1),
				new CategoryMonthlyTotalBuilder().build(5)
			));

		this.controller.categoryMonthlyTotals(LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1));

		verify(this.categoryMonthlyTotalResponseMapper).map(new CategoryMonthlyTotalBuilder().build(1));
		verify(this.categoryMonthlyTotalResponseMapper).map(new CategoryMonthlyTotalBuilder().build(5));
	}

	@Test
	void given_totals_when_mapped_then_return_them() {
		when(this.getCategoryMonthlyTotalsUseCase.execute(any(), any()))
			.thenReturn(List.of(
				new CategoryMonthlyTotalBuilder().build(2),
				new CategoryMonthlyTotalBuilder().build(8)
			));
		when(this.categoryMonthlyTotalResponseMapper.map(any()))
			.thenReturn(new CategoryMonthlyTotalResponseBuilder().build(4))
			.thenReturn(new CategoryMonthlyTotalResponseBuilder().build(6));

		ResponseEntity<CategoryMonthlyTotalsResponse> response = this.controller.categoryMonthlyTotals(
			LocalDate.of(2023, 1, 1),
			LocalDate.of(2024, 1, 1)
		);

		assertEquals(200, response.getStatusCode().value());
		assertEquals(
			new CategoryMonthlyTotalsResponse(
				Arrays.asList(
					new CategoryMonthlyTotalResponseBuilder().build(4),
					new CategoryMonthlyTotalResponseBuilder().build(6)
				)
			),
			response.getBody()
		);
	}

}
