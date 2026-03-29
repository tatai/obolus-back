package es.tatai.obolus.back.domain.use_case.analytics;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryBuilder;
import es.tatai.obolus.back.domain.model.CategoryMonthlyTotal;
import es.tatai.obolus.back.domain.model.TransactionCategoryMonthTotal;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetCategoryMonthlyTotalsUseCaseTest {

	@InjectMocks
	private GetCategoryMonthlyTotalsUseCase useCase;

	@Mock
	private TransactionRepository transactionRepository;

	@Mock
	private CategoryRepository categoryRepository;

	@Test
	void given_date_range_then_request_aggregates_from_repository() {
		this.useCase.execute(LocalDate.of(2024, 2, 1), LocalDate.of(2025, 2, 1));

		verify(this.transactionRepository).aggregateCategoryTotalsByMonth(
			LocalDate.of(2024, 2, 1),
			LocalDate.of(2025, 2, 1)
		);
	}

	@Test
	void given_date_range_then_load_all_categories() {
		this.useCase.execute(LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1));

		verify(this.categoryRepository).findAll();
	}

	@Test
	void given_aggregates_when_categories_available_then_return_enriched_totals() {
		Category category3 = new CategoryBuilder().build(3);
		Category category8 = new CategoryBuilder().build(8);
		when(this.transactionRepository.aggregateCategoryTotalsByMonth(any(), any()))
			.thenReturn(List.of(
				new TransactionCategoryMonthTotal(FakeUuid.uuid(3), 2024, 4, BigDecimal.valueOf(550.00)),
				new TransactionCategoryMonthTotal(FakeUuid.uuid(8), 2024, 7, BigDecimal.valueOf(320.00)),
				new TransactionCategoryMonthTotal(FakeUuid.uuid(3), 2024, 9, BigDecimal.valueOf(410.00))
			));
		when(this.categoryRepository.findAll()).thenReturn(Arrays.asList(category3, category8));

		List<CategoryMonthlyTotal> result = this.useCase.execute(LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1));

		assertEquals(
			List.of(
				new CategoryMonthlyTotal(category3, 2024, 4, BigDecimal.valueOf(550.00)),
				new CategoryMonthlyTotal(category8, 2024, 7, BigDecimal.valueOf(320.00)),
				new CategoryMonthlyTotal(category3, 2024, 9, BigDecimal.valueOf(410.00))
			),
			result
		);
	}

}
