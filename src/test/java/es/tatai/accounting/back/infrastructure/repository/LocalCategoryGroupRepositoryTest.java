package es.tatai.accounting.back.infrastructure.repository;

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

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalCategoryGroupRepositoryTest {

	@InjectMocks
	private LocalCategoryGroupRepository repository;

	@Mock
	private Repository<CategoryGroupEntity> categoryGroupRepository;

	@Mock
	private CategoryGroupMapper categoryGroupMapper;

	@Test
	void given_input_then_load_category_groups() {
		this.repository.findAll();

		verify(this.categoryGroupRepository).execute(any(), eq(CategoryGroupEntity.class));
	}

	@Test
	void given_input_when_entities_are_loaded_then_create_category_groups() {
		when(this.categoryGroupRepository.execute(any(), eq(CategoryGroupEntity.class)))
			.thenReturn(Arrays.asList(
				new CategoryGroupEntityBuilder().build(7),
				new CategoryGroupEntityBuilder().build(4)
			));

		this.repository.findAll();

		verify(this.categoryGroupMapper).map(new CategoryGroupEntityBuilder().build(7));
		verify(this.categoryGroupMapper).map(new CategoryGroupEntityBuilder().build(4));
	}

	@Test
	void given_category_groups_then_return_them() {
		when(this.categoryGroupRepository.execute(any(), eq(CategoryGroupEntity.class)))
			.thenReturn(new CategoryGroupEntityBuilder().buildList(3));
		when(this.categoryGroupMapper.map(any()))
			.thenReturn(new CategoryGroupBuilder().build(8))
			.thenReturn(new CategoryGroupBuilder().build(5))
			.thenReturn(new CategoryGroupBuilder().build(3));

		List<CategoryGroup> categoryGroups = this.repository.findAll();

		assertEquals(
			Arrays.asList(
				new CategoryGroupBuilder().build(8),
				new CategoryGroupBuilder().build(5),
				new CategoryGroupBuilder().build(3)
			),
			categoryGroups
		);
	}

}

