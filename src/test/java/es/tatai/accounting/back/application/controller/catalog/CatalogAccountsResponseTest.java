package es.tatai.accounting.back.application.controller.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogAccountsResponseTest {

	@Test
	void given_values_then_return_them() {
		CatalogAccountsResponse response = new CatalogAccountsResponse(new CatalogAccountResponseBuilder().buildList(3));

		assertEquals(new CatalogAccountResponseBuilder().buildList(3), response.accounts());
	}

}
