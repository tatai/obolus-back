package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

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
