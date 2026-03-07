package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.Builder;

public class PlaceUpdateRequestBuilder extends Builder<PlaceUpdateRequest> {

	@Override
	public PlaceUpdateRequest build(int seed) {
		return new PlaceUpdateRequest().setName("::name-" + seed + "::").setLabel("::label-" + seed + "::");
	}

}
