package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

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
