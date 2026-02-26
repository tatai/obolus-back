package es.tatai.accounting.back.application.controller.account;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AccountListResponseTest {

	@Test
	void given_values_then_return_them() {
		AccountListResponse response = new AccountListResponse(new AccountResponseBuilder().buildList(5));

		assertEquals(new AccountResponseBuilder().buildList(5), response.accounts());
	}

}