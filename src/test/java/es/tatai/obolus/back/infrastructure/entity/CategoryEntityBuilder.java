package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class CategoryEntityBuilder extends Builder<CategoryEntity> {

	@Override
	public CategoryEntity build(int seed) {
		return new CategoryEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setLabel("::label-" + seed + "::")
			.setCategoryGroupId(FakeUuid.uuid(100 + seed))
			.setExpense(seed % 2 == 0)
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}

