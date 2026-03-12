package es.tatai.accounting.back.application.controller.merchant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class MerchantCreateRequestTest {

	@Test
	void given_values_then_return_name() {
		MerchantCreateRequest request = new MerchantCreateRequest().setName("::name::");

		assertEquals("::name::", request.getName());
	}

}
