package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.Builder;

public class PlaceCreateRequestBuilder extends Builder<PlaceCreateRequest> {

	@Override
	public PlaceCreateRequest build(int seed) {
		return new PlaceCreateRequest().setName("::name-" + seed + "::").setLabel("::label-" + seed + "::");
	}

}
