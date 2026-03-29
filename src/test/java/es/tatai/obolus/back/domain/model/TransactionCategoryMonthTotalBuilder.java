package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeUuid;

import java.math.BigDecimal;

public class TransactionCategoryMonthTotalBuilder extends Builder<TransactionCategoryMonthTotal> {

	@Override
	public TransactionCategoryMonthTotal build(int seed) {
		return new TransactionCategoryMonthTotal(
			FakeUuid.uuid(seed),
			2020 + seed,
			(seed % 12) + 1,
			BigDecimal.valueOf(seed / 100.0)
		);
	}

}
