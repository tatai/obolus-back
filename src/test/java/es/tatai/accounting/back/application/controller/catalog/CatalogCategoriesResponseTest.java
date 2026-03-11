package es.tatai.accounting.back.application.controller.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogCategoriesResponseTest {

	@Test
	void given_values_then_return_them() {
		CatalogCategoriesResponse response = new CatalogCategoriesResponse(new CatalogCategoryResponseBuilder().buildList(6));

		assertEquals(new CatalogCategoryResponseBuilder().buildList(6), response.categories());
	}

}
