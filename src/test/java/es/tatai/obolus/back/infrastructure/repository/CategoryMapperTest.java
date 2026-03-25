package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import es.tatai.obolus.back.infrastructure.entity.CategoryEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntityBuilder;
import org.junit.jupiter.api.Nested;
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

	@Nested
	class MapWithCategoryGroupEntity {

		@Test
		void given_input_then_map_category_group() {
			mapper.map(
				new CategoryEntity()
					.setId(FakeUuid.uuid(7))
					.setName("::name::")
					.setLabel("::label::")
					.setCategoryGroupId(FakeUuid.uuid(4))
					.setExpense(true)
					.setCreatedAt(FakeClock.dateTime(3)),
				new CategoryGroupEntity()
					.setId(FakeUuid.uuid(4))
					.setName("::category-group-name::")
					.setCreatedAt(FakeClock.dateTime(2))
			);

			verify(categoryGroupMapper).map(
				new CategoryGroupEntity()
					.setId(FakeUuid.uuid(4))
					.setName("::category-group-name::")
					.setCreatedAt(FakeClock.dateTime(2))
			);
		}

		@Test
		void given_input_then_map_values() {
			when(categoryGroupMapper.map(any())).thenReturn(new CategoryGroupBuilder().build(5));

			Category category = mapper.map(
				new CategoryEntity()
					.setId(FakeUuid.uuid(7))
					.setName("::name::")
					.setLabel("::label::")
					.setCategoryGroupId(FakeUuid.uuid(4))
					.setExpense(true)
					.setCreatedAt(FakeClock.dateTime(3)),
				new CategoryGroupEntityBuilder().build(2)
			);

			assertEquals(
				new Category(
					FakeUuid.uuid(7),
					"::name::",
					"::label::",
					new CategoryGroupBuilder().build(5),
					true,
					FakeClock.dateTime(3)
				),
				category
			);
		}

	}

	@Nested
	class MapWithCategoryGroup {

		@Test
		void given_input_then_map_values() {
			Category category = mapper.map(
				new CategoryEntity()
					.setId(FakeUuid.uuid(9))
					.setName("::name::")
					.setLabel("::label::")
					.setCategoryGroupId(FakeUuid.uuid(6))
					.setExpense(false)
					.setCreatedAt(FakeClock.dateTime(1)),
				new CategoryGroupBuilder().build(6)
			);

			assertEquals(
				new Category(
					FakeUuid.uuid(9),
					"::name::",
					"::label::",
					new CategoryGroupBuilder().build(6),
					false,
					FakeClock.dateTime(1)
				),
				category
			);
		}

	}

}

