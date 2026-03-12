package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.domain.model.Place;

public class CatalogPlaceResponseMapper {

	public CatalogPlaceResponse map(Place place) {
		return new CatalogPlaceResponse(place.id(), place.name());
	}

}
