package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class CategoryBuilder extends Builder<Category> {

	@Override
	public Category build(int seed) {
		return new Category(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			"::label-" + seed + "::",
			new CategoryGroupBuilder().build(seed),
			seed % 2 == 0,
			FakeClock.dateTime(seed)
		);
	}

}

