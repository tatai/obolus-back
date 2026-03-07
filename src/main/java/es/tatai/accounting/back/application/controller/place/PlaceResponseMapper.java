package es.tatai.accounting.back.application.controller.place;

import es.tatai.accounting.back.domain.model.Place;

public class PlaceResponseMapper {

	public PlaceResponse map(Place place) {
		return new PlaceResponse(place.id(), place.name(), place.label(), place.createdAt());
	}

}
