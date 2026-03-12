package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class CategoryGroupBuilder extends Builder<CategoryGroup> {

	@Override
	public CategoryGroup build(int seed) {
		return new CategoryGroup(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}

