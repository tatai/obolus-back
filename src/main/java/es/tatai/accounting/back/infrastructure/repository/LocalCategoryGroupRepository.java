package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class LocalCategoryGroupRepository implements CategoryGroupRepository {

	private final Repository<CategoryGroupEntity> categoryGroupRepository;
	private final CategoryGroupMapper categoryGroupMapper;

	@Override
	public List<CategoryGroup> findAll() {
		return this.categoryGroupRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<CategoryGroupEntity> query) -> query.from(CategoryGroupEntity.class),
			CategoryGroupEntity.class
		).stream().map(this.categoryGroupMapper::map).toList();
	}

}

