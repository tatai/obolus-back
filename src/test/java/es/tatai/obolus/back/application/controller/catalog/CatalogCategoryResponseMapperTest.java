package es.tatai.obolus.back.application.controller.catalog;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogCategoryResponseMapperTest {

	@InjectMocks
	private CatalogCategoryResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		CatalogCategoryResponse response = this.mapper.map(
			new Category(
				FakeUuid.uuid(5),
				"::name::",
				"::label::",
				new CategoryGroup(FakeUuid.uuid(1), "::group::", FakeClock.dateTime(1)),
				true,
				FakeClock.dateTime(5)
			)
		);

		assertEquals(
			new CatalogCategoryResponse(
				FakeUuid.uuid(5),
				"::name::",
				new CatalogCategoryGroupResponse(FakeUuid.uuid(1), "::group::")
			),
			response
		);
	}

}
