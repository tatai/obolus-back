package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity_;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalPlaceRepositoryHelper {

	private final Repository<PlaceEntity> placeRepository;
	private final PlaceMapper placeMapper;

	public Optional<Place> find(UUID id) {
		return this.placeRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<PlaceEntity> query) -> {
					Root<PlaceEntity> place = query.from(PlaceEntity.class);

					query.where(builder.equal(place.get(PlaceEntity_.id), id));
				},
				PlaceEntity.class
			)
			.map(this.placeMapper::map);
	}

	public Optional<Place> findByLabel(String label) {
		return this.placeRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<PlaceEntity> query) -> {
					Root<PlaceEntity> place = query.from(PlaceEntity.class);

					query.where(builder.equal(place.get(PlaceEntity_.label), label));
				},
				PlaceEntity.class
			)
			.map(this.placeMapper::map);
	}

}
