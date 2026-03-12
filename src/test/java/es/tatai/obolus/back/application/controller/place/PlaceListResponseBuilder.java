package es.tatai.obolus.back.application.controller.place;

import es.tatai.obolus.back.Builder;

public class PlaceListResponseBuilder extends Builder<PlaceListResponse> {

	@Override
	public PlaceListResponse build(int seed) {
		return new PlaceListResponse(
			new PlaceResponseBuilder().buildList(seed)
		);
	}

}
