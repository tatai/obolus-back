package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.service.LabelGenerator;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity_;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalPlaceRepository implements PlaceRepository {

	private final Repository<PlaceEntity> placeRepository;
	private final LocalPlaceRepositoryHelper localPlaceRepositoryHelper;
	private final PlaceMapper placeMapper;
	private final LabelGenerator labelGenerator;
	private final Clock clock;

	@Override
	public List<Place> findAll() {
		return this.placeRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<PlaceEntity> query) -> {
				Root<PlaceEntity> place = query.from(PlaceEntity.class);
				query.orderBy(builder.asc(place.get(PlaceEntity_.name)));
			},
			PlaceEntity.class
		).stream().map(this.placeMapper::map).toList();
	}

	@Override
	public Optional<Place> find(UUID id) {
		return this.localPlaceRepositoryHelper.find(id);
	}

	@Override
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

	@Override
	public Place create(String name) throws ResourceCreateException {
		PlaceEntity place;
		try {
			place = this.placeRepository.insert(
				new PlaceEntity().setName(name)
					.setLabel(this.labelGenerator.generate(name))
					.setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		return this.placeMapper.map(place);
	}

	@Override
	public Place update(
		UUID id,
		String name
	) throws ResourceUpdateException, ResourceNotAvailableException {
		String label = this.labelGenerator.generate(name);
		int affectedRows;
		try {
			affectedRows = this.placeRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<PlaceEntity> query) -> {
					Root<PlaceEntity> place = query.from(PlaceEntity.class);

					query.set(place.get(PlaceEntity_.name), name)
						.set(place.get(PlaceEntity_.label), label)
						.where(builder.equal(place.get(PlaceEntity_.id), id));
				},
				PlaceEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update any place with id " + id);
		}

		return this.localPlaceRepositoryHelper.find(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load place with id " + id));
	}

	@Override
	public boolean isValid(UUID id) {
		return this.placeRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<PlaceEntity> place = query.from(PlaceEntity.class);

				query.select(builder.count(place)).where(builder.equal(place.get(PlaceEntity_.id), id));
			}
		) > 0;
	}

}
