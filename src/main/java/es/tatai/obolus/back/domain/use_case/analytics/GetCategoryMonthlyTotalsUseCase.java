package es.tatai.obolus.back.domain.use_case.analytics;

import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryMonthlyTotal;
import es.tatai.obolus.back.domain.model.TransactionCategoryMonthTotal;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class GetCategoryMonthlyTotalsUseCase {

	private final TransactionRepository transactionRepository;
	private final CategoryRepository categoryRepository;

	public List<CategoryMonthlyTotal> execute(LocalDate fromDate, LocalDate toDate) {
		List<TransactionCategoryMonthTotal> aggregates = this.transactionRepository.aggregateCategoryTotalsByMonth(
			fromDate,
			toDate
		);

		Map<UUID, Category> categories = this.categoryRepository.findAll().stream()
			.collect(Collectors.toMap(Category::id, Function.identity()));

		return aggregates.stream()
			.map((TransactionCategoryMonthTotal aggregate) -> new CategoryMonthlyTotal(
				categories.get(aggregate.categoryId()),
				aggregate.year(),
				aggregate.month(),
				aggregate.total()
			))
			.toList();
	}

}
