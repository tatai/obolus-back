package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.Builder;

public class PlaceListResponseBuilder extends Builder<PlaceListResponse> {

	@Override
	public PlaceListResponse build(int seed) {
		return new PlaceListResponse(
			new PlaceResponseBuilder().buildList(seed)
		);
	}

}
