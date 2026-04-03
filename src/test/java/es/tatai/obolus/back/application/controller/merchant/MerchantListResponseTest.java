package es.tatai.obolus.back.application.controller.merchant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantListResponseTest {

	@Test
	void given_values_then_return_them() {
		MerchantListResponse response = new MerchantListResponse(
			new MerchantResponseBuilder().buildList(3),
			2,
			7,
			14L
		);

		assertEquals(new MerchantResponseBuilder().buildList(3), response.merchants());
		assertEquals(2, response.page());
		assertEquals(7, response.totalPages());
		assertEquals(14L, response.totalItems());
	}

}
