package es.tatai.obolus.back.application.controller.place;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class PlaceResponseBuilder extends Builder<PlaceResponse> {

	@Override
	public PlaceResponse build(int seed) {
		return new PlaceResponse(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}
