package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class PlaceResponseBuilder extends Builder<PlaceResponse> {

	@Override
	public PlaceResponse build(int seed) {
		return new PlaceResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			"::label-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}
