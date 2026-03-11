package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogCategoryGroupResponseMapperTest {

	@InjectMocks
	private CatalogCategoryGroupResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		CatalogCategoryGroupResponse response = this.mapper.map(
			new CategoryGroup(FakeUuid.uuid(3), "::name::", FakeClock.dateTime(6))
		);

		assertEquals(new CatalogCategoryGroupResponse(FakeUuid.uuid(3), "::name::"), response);
	}

}
