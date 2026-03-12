package es.tatai.obolus.back.application.controller.place;

import es.tatai.obolus.back.Builder;

public class PlaceCreateRequestBuilder extends Builder<PlaceCreateRequest> {

	@Override
	public PlaceCreateRequest build(int seed) {
		return new PlaceCreateRequest().setName("::name-" + seed + "::");
	}

}
