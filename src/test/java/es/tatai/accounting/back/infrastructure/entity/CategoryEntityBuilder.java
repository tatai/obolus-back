package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class CategoryEntityBuilder extends Builder<CategoryEntity> {

	@Override
	public CategoryEntity build(int seed) {
		return new CategoryEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setLabel("::label-" + seed + "::")
			.setCategoryGroupId(FakeUuid.uuid(100 + seed))
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}

