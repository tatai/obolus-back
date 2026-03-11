package es.tatai.accounting.back.application.controller.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogProductsResponseTest {

	@Test
	void given_values_then_return_them() {
		CatalogProductsResponse response = new CatalogProductsResponse(new CatalogProductResponseBuilder().buildList(2));

		assertEquals(new CatalogProductResponseBuilder().buildList(2), response.products());
	}

}
