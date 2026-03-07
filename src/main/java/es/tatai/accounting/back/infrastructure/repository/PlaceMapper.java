package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Place;
import es.tatai.accounting.back.infrastructure.entity.PlaceEntity;

public class PlaceMapper {

	public Place map(PlaceEntity entity) {
		return new Place(entity.getId(), entity.getName(), entity.getLabel(), entity.getCreatedAt());
	}

}
