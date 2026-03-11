package es.tatai.accounting.back.application.controller.catalog;

import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CatalogCategoryResponseTest {

	@Test
	void given_values_then_return_them() {
		CatalogCategoryResponse response = new CatalogCategoryResponse(
			FakeUuid.uuid(5),
			"::name::",
			new CatalogCategoryGroupResponseBuilder().build(8)
		);

		assertEquals(FakeUuid.uuid(5), response.id());
		assertEquals("::name::", response.name());
		assertEquals(new CatalogCategoryGroupResponseBuilder().build(8), response.categoryGroup());
	}

}
