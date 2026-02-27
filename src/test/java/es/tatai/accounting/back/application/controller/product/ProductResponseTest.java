package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.application.controller.account.AccountResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductResponseTest {

	@Test
	void given_values_then_return_them() {
		ProductResponse response = new ProductResponse(
			FakeUuid.uuid(7),
			"::name::",
			new AccountResponse(FakeUuid.uuid(3), "::account-name::")
		);

		assertEquals(FakeUuid.uuid(7), response.id());
		assertEquals("::name::", response.name());
		assertEquals(new AccountResponse(FakeUuid.uuid(3), "::account-name::"), response.account());
	}

}

