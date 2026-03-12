package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class PlaceBuilder extends Builder<Place> {

	@Override
	public Place build(int seed) {
		return new Place(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			"::label-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}
