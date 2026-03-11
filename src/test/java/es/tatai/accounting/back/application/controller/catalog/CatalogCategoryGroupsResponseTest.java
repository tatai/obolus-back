package es.tatai.accounting.back.application.controller.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogCategoryGroupsResponseTest {

	@Test
	void given_values_then_return_them() {
		CatalogCategoryGroupsResponse response = new CatalogCategoryGroupsResponse(new CatalogCategoryGroupResponseBuilder().buildList(
			5));

		assertEquals(new CatalogCategoryGroupResponseBuilder().buildList(5), response.categoryGroups());
	}

}
