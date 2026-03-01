package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class CategoryBuilder extends Builder<Category> {

	@Override
	public Category build(int seed) {
		return new Category(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			"::label-" + seed + "::",
			new CategoryGroupBuilder().build(seed),
			FakeClock.dateTime(seed)
		);
	}

}

