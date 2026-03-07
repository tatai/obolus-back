package es.tatai.accounting.back.application.controller.merchant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantListResponseTest {

	@Test
	void given_values_then_return_them() {
		MerchantListResponse response = new MerchantListResponse(new MerchantResponseBuilder().buildList(5));

		assertEquals(new MerchantResponseBuilder().buildList(5), response.merchants());
	}

}
