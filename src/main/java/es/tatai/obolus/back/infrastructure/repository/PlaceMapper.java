package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity;

public class PlaceMapper {

	public Place map(PlaceEntity entity) {
		return new Place(entity.getId(), entity.getName(), entity.getLabel(), entity.getCreatedAt());
	}

}
