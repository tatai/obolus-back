package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntityBuilder;
import es.tatai.tools.database_query.Repository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalCategoryGroupRepositoryHelperTest {

	@InjectMocks
	private LocalCategoryGroupRepositoryHelper repositoryHelper;

	@Mock
	private Repository<CategoryGroupEntity> categoryGroupRepository;

	@Mock
	private CategoryGroupMapper categoryGroupMapper;

	@Test
	void given_input_then_load_entity() {
		this.repositoryHelper.find(FakeUuid.uuid(6));

		verify(this.categoryGroupRepository).fetchOne(any(), eq(CategoryGroupEntity.class));
	}

	@Test
	void given_id_when_entity_is_available_then_create_category_group() {
		when(this.categoryGroupRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new CategoryGroupEntityBuilder().build(7)));

		this.repositoryHelper.find(FakeUuid.uuid(3));

		verify(this.categoryGroupMapper).map(new CategoryGroupEntityBuilder().build(7));
	}

	@Test
	void given_entity_when_category_group_is_ready_then_return_it() {
		when(this.categoryGroupRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new CategoryGroupEntityBuilder().build(2)));
		when(this.categoryGroupMapper.map(any())).thenReturn(new CategoryGroupBuilder().build(4));

		Optional<CategoryGroup> categoryGroup = this.repositoryHelper.find(FakeUuid.uuid(8));

		assertEquals(Optional.of(new CategoryGroupBuilder().build(4)), categoryGroup);
	}

	@Test
	void given_update_when_entity_is_not_available_then_return_empty() {
		assertEquals(Optional.empty(), this.repositoryHelper.find(FakeUuid.uuid(2)));
	}

}

