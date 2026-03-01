package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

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

