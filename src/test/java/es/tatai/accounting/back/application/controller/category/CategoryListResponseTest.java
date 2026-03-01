package es.tatai.accounting.back.application.controller.category;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class CategoryListResponseTest {

	@Test
	void given_values_then_return_them() {
		CategoryListResponse response = new CategoryListResponse(new CategoryResponseBuilder().buildList(5));

		assertEquals(new CategoryResponseBuilder().buildList(5), response.categories());
	}

}

