package es.tatai.accounting.back.application.controller.category;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.application.controller.category_group.CategoryGroupResponseBuilder;
import es.tatai.accounting.back.application.controller.category_group.CategoryGroupResponseMapper;
import es.tatai.accounting.back.domain.model.Category;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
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
class CategoryResponseMapperTest {

	@InjectMocks
	private CategoryResponseMapper mapper;

	@Mock
	private CategoryGroupResponseMapper categoryGroupResponseMapper;

	@Test
	void given_input_then_map_category_group() {
		this.mapper.map(
			new Category(
				FakeUuid.uuid(7),
				"::category-name::",
				"::label::",
				new CategoryGroupBuilder().build(4),
				FakeClock.dateTime(3)
			)
		);

		verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(4));
	}

	@Test
	void given_input_then_map_values() {
		when(this.categoryGroupResponseMapper.map(any())).thenReturn(new CategoryGroupResponseBuilder().build(5));

		CategoryResponse response = this.mapper.map(
			new Category(
				FakeUuid.uuid(7),
				"::category-name::",
				"::label::",
				new CategoryGroupBuilder().build(4),
				FakeClock.dateTime(3)
			)
		);

		assertEquals(
			new CategoryResponse(FakeUuid.uuid(7), "::category-name::", new CategoryGroupResponseBuilder().build(5)),
			response
		);
	}

}

