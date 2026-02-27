package es.tatai.accounting.back.application.controller.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductListResponseTest {

	@Test
	void given_values_then_return_them() {
		ProductListResponse response = new ProductListResponse(new ProductResponseBuilder().buildList(5));

		assertEquals(new ProductResponseBuilder().buildList(5), response.products());
	}

}

