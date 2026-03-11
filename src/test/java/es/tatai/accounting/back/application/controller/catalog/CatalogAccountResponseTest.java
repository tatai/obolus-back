package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogAccountResponseTest {

	@Test
	void given_values_then_return_them() {
		CatalogAccountResponse response = new CatalogAccountResponse(FakeUuid.uuid(4), "::name::");

		assertEquals(FakeUuid.uuid(4), response.id());
		assertEquals("::name::", response.name());
	}

}
