package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class CategoryGroupEntityBuilder extends Builder<CategoryGroupEntity> {

	@Override
	public CategoryGroupEntity build(int seed) {
		return new CategoryGroupEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}

