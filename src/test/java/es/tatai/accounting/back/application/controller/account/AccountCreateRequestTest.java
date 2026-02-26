package es.tatai.accounting.back.application.controller.account;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AccountCreateRequestTest {

	@Test
	void given_values_then_return_them() {
		AccountCreateRequest request = new AccountCreateRequest().setName("::name::");

		assertEquals("::name::", request.getName());
	}

}

