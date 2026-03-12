package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class PlaceEntityBuilder extends Builder<PlaceEntity> {

	@Override
	public PlaceEntity build(int seed) {
		return new PlaceEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setLabel("::label-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}
