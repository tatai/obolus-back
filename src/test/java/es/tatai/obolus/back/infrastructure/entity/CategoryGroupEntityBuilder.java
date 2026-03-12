package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class CategoryGroupEntityBuilder extends Builder<CategoryGroupEntity> {

	@Override
	public CategoryGroupEntity build(int seed) {
		return new CategoryGroupEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}

