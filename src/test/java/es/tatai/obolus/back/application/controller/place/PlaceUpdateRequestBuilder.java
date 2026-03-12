package es.tatai.obolus.back.application.controller.place;

import es.tatai.obolus.back.Builder;

public class PlaceUpdateRequestBuilder extends Builder<PlaceUpdateRequest> {

	@Override
	public PlaceUpdateRequest build(int seed) {
		return new PlaceUpdateRequest().setName("::name-" + seed + "::");
	}

}
