package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity_;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalCategoryGroupRepositoryHelper {

	private final Repository<CategoryGroupEntity> categoryGroupRepository;
	private final CategoryGroupMapper categoryGroupMapper;

	public Optional<CategoryGroup> find(UUID id) {
		return this.categoryGroupRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<CategoryGroupEntity> query) -> {
					Root<CategoryGroupEntity> categoryGroup = query.from(CategoryGroupEntity.class);

					query.where(builder.equal(categoryGroup.get(CategoryGroupEntity_.id), id));
				},
				CategoryGroupEntity.class
			)
			.map(this.categoryGroupMapper::map);
	}

}

