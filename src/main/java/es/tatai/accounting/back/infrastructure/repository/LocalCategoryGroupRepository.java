package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity_;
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
public class LocalCategoryGroupRepository implements CategoryGroupRepository {

	private final Repository<CategoryGroupEntity> categoryGroupRepository;
	private final LocalCategoryGroupRepositoryHelper localCategoryGroupRepositoryHelper;
	private final CategoryGroupMapper categoryGroupMapper;
	private final Clock clock;

	@Override
	public List<CategoryGroup> findAll() {
		return this.categoryGroupRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<CategoryGroupEntity> query) -> {
				Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);
				query.orderBy(builder.asc(categoryGroup.get(CategoryGroupEntity_.name)));
			},
			CategoryGroupEntity.class
		).stream().map(this.categoryGroupMapper::map).toList();
	}

	@Override
	public Optional<CategoryGroup> find(UUID id) {
		return this.localCategoryGroupRepositoryHelper.find(id);
	}

	@Override
	public CategoryGroup create(String name) throws ResourceCreateException {
		CategoryGroupEntity categoryGroup;
		try {
			categoryGroup = this.categoryGroupRepository.insert(
				new CategoryGroupEntity().setName(name).setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		return this.categoryGroupMapper.map(categoryGroup);
	}

	@Override
	public CategoryGroup update(UUID id, String name) throws ResourceUpdateException, ResourceNotAvailableException {
		int affectedRows;
		try {
			affectedRows = this.categoryGroupRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<CategoryGroupEntity> query) -> {
					Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);

					query.set(categoryGroup.get(CategoryGroupEntity_.name), name)
						.where(builder.equal(categoryGroup.get(CategoryGroupEntity_.id), id));
				},
				CategoryGroupEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update any category group with id " + id);
		}

		return this.localCategoryGroupRepositoryHelper.find(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load category group with id " + id));
	}

	@Override
	public boolean isValid(UUID id) {
		return this.categoryGroupRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);

				query.select(builder.count(categoryGroup))
					.where(builder.equal(categoryGroup.get(CategoryGroupEntity_.id), id));
			}
		) > 0;
	}

}

