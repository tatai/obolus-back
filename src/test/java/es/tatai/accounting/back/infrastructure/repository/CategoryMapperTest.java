package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Category;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.infrastructure.entity.CategoryEntity;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntityBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryMapperTest {

	@InjectMocks
	private CategoryMapper mapper;

	@Mock
	private CategoryGroupMapper categoryGroupMapper;

	@Test
	void given_input_then_map_category_group() {
		this.mapper.map(
			new CategoryEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setLabel("::label::")
				.setCategoryGroupId(FakeUuid.uuid(4))
				.setCreatedAt(FakeClock.dateTime(3)),
			new CategoryGroupEntity()
				.setId(FakeUuid.uuid(4))
				.setName("::category-group-name::")
				.setCreatedAt(FakeClock.dateTime(2))
		);

		verify(this.categoryGroupMapper).map(
			new CategoryGroupEntity()
				.setId(FakeUuid.uuid(4))
				.setName("::category-group-name::")
				.setCreatedAt(FakeClock.dateTime(2))
		);
	}

	@Test
	void given_input_then_map_values() {
		when(this.categoryGroupMapper.map(any())).thenReturn(new CategoryGroupBuilder().build(5));

		Category category = this.mapper.map(
			new CategoryEntity()
				.setId(FakeUuid.uuid(7))
				.setName("::name::")
				.setLabel("::label::")
				.setCategoryGroupId(FakeUuid.uuid(4))
				.setCreatedAt(FakeClock.dateTime(3)),
			new CategoryGroupEntityBuilder().build(2)
		);

		assertEquals(
			new Category(
				FakeUuid.uuid(7),
				"::name::",
				"::label::",
				new CategoryGroupBuilder().build(5),
				FakeClock.dateTime(3)
			),
			category
		);
	}

}

