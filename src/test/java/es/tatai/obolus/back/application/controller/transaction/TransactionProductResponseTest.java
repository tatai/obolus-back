package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionProductResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionProductResponse response = new TransactionProductResponse(
			FakeUuid.uuid(8),
			"::product-name::",
			new TransactionAccountResponse(FakeUuid.uuid(3), "::account-name::")
		);

		assertEquals(FakeUuid.uuid(8), response.id());
		assertEquals("::product-name::", response.name());
		assertEquals(new TransactionAccountResponse(FakeUuid.uuid(3), "::account-name::"), response.account());
	}

}
