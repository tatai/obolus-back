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
			new CategoryGroup(FakeUuid.uuid(7), "::name::", FakeClock.dateTime(7))
		);

		assertEquals(new CatalogCategoryGroupResponse(FakeUuid.uuid(7), "::name::"), response);
	}

}
