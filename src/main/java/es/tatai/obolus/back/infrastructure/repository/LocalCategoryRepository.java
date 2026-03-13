package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.service.LabelGenerator;
import es.tatai.obolus.back.infrastructure.entity.CategoryEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryEntity_;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntity_;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import jakarta.persistence.Tuple;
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
public class LocalCategoryRepository implements CategoryRepository {

	private final Repository<CategoryEntity> categoryRepository;
	private final Repository<CategoryGroupEntity> categoryGroupRepository;
	private final CategoryMapper categoryMapper;
	private final LabelGenerator labelGenerator;
	private final Clock clock;

	@Override
	public List<Category> findAll() {
		List<Tuple> results = this.categoryRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<CategoryEntity> category = query.from(CategoryEntity.class);
				Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);

				query.multiselect(category, categoryGroup)
					.where(builder.equal(
						category.get(CategoryEntity_.categoryGroupId),
						categoryGroup.get(CategoryGroupEntity_.id)
					))
					.orderBy(builder.asc(category.get(CategoryEntity_.name)));
			}
		);

		return results.stream()
			.map(tuple -> this.categoryMapper.map(
				tuple.get(0, CategoryEntity.class),
				tuple.get(1, CategoryGroupEntity.class)
			))
			.toList();
	}

	@Override
	public List<Category> findAllByCategoryGroupId(UUID categoryGroupId) {
		List<Tuple> results = this.categoryRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<CategoryEntity> category = query.from(CategoryEntity.class);
				Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);

				query.multiselect(category, categoryGroup)
					.where(
						builder.equal(category.get(CategoryEntity_.categoryGroupId), categoryGroupId),
						builder.equal(
							category.get(CategoryEntity_.categoryGroupId),
							categoryGroup.get(CategoryGroupEntity_.id)
						)
					);
			}
		);

		return results.stream()
			.map(tuple -> this.categoryMapper.map(
				tuple.get(0, CategoryEntity.class),
				tuple.get(1, CategoryGroupEntity.class)
			))
			.toList();
	}

	@Override
	public Optional<Category> find(UUID id) {
		List<Tuple> results = this.categoryRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<CategoryEntity> category = query.from(CategoryEntity.class);
				Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);

				query.multiselect(category, categoryGroup)
					.where(
						builder.equal(category.get(CategoryEntity_.id), id),
						builder.equal(
							category.get(CategoryEntity_.categoryGroupId),
							categoryGroup.get(CategoryGroupEntity_.id)
						)
					);
			}
		);

		if(results.isEmpty()) {
			return Optional.empty();
		}

		Tuple tuple = results.getFirst();
		return Optional.of(this.categoryMapper.map(
			tuple.get(0, CategoryEntity.class),
			tuple.get(1, CategoryGroupEntity.class)
		));
	}

	@Override
	public Optional<Category> findByLabel(String label) {
		List<Tuple> results = this.categoryRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<Tuple> query) -> {
				Root<CategoryEntity> category = query.from(CategoryEntity.class);
				Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);

				query.multiselect(category, categoryGroup)
					.where(
						builder.equal(category.get(CategoryEntity_.label), label),
						builder.equal(
							category.get(CategoryEntity_.categoryGroupId),
							categoryGroup.get(CategoryGroupEntity_.id)
						)
					);
			}
		);

		if(results.isEmpty()) {
			return Optional.empty();
		}

		Tuple tuple = results.getFirst();
		return Optional.of(this.categoryMapper.map(
			tuple.get(0, CategoryEntity.class),
			tuple.get(1, CategoryGroupEntity.class)
		));
	}

	@Override
	public Category create(String name, UUID categoryGroupId) throws ResourceCreateException {
		CategoryEntity categoryEntity;
		try {
			categoryEntity = this.categoryRepository.insert(
				new CategoryEntity()
					.setName(name)
					.setLabel(this.labelGenerator.generate(name))
					.setCategoryGroupId(categoryGroupId)
					.setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		CategoryGroupEntity categoryGroupEntity = this.categoryGroupRepository.fetchOne(
			(CriteriaBuilder builder, CriteriaQuery<CategoryGroupEntity> query) -> {
				Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);
				query.where(builder.equal(categoryGroup.get(CategoryGroupEntity_.id), categoryGroupId));
			},
			CategoryGroupEntity.class
		).orElseThrow(() -> new ResourceCreateException(new RuntimeException("Category group not found")));

		return this.categoryMapper.map(categoryEntity, categoryGroupEntity);
	}

	@Override
	public Category update(
		UUID id,
		String name,
		UUID categoryGroupId
	) throws ResourceUpdateException, ResourceNotAvailableException {
		int affectedRows;
		try {
			affectedRows = this.categoryRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<CategoryEntity> query) -> {
					Root<CategoryEntity> category = query.from(CategoryEntity.class);

					query.set(category.get(CategoryEntity_.name), name)
						.set(category.get(CategoryEntity_.categoryGroupId), categoryGroupId)
						.where(builder.equal(category.get(CategoryEntity_.id), id));
				},
				CategoryEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update any category with id " + id);
		}

		return this.find(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load category with id " + id));
	}

	@Override
	public boolean isValid(UUID id) {
		return this.categoryRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<CategoryEntity> category = query.from(CategoryEntity.class);

				query.select(builder.count(category)).where(builder.equal(category.get(CategoryEntity_.id), id));
			}
		) > 0;
	}

}

