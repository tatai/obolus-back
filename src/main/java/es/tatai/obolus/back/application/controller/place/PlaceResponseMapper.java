package es.tatai.obolus.back.application.controller.place;

import es.tatai.obolus.back.domain.model.Place;

public class PlaceResponseMapper {

	public PlaceResponse map(Place place) {
		return new PlaceResponse(place.id(), place.name(), place.createdAt());
	}

}
