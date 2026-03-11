package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.domain.model.Place;

public class CatalogPlaceResponseMapper {

	public CatalogPlaceResponse map(Place place) {
		return new CatalogPlaceResponse(place.id(), place.name());
	}

}
