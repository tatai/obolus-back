package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogProductResponseTest {

	@Test
	void given_values_then_return_them() {
		CatalogProductResponse response = new CatalogProductResponse(
			FakeUuid.uuid(9),
			"::name::",
			new CatalogAccountResponseBuilder().build(3)
		);

		assertEquals(FakeUuid.uuid(9), response.id());
		assertEquals("::name::", response.name());
		assertEquals(new CatalogAccountResponseBuilder().build(3), response.account());
	}

}
