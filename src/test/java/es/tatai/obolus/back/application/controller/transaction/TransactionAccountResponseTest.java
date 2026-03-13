package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionAccountResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionAccountResponse response = new TransactionAccountResponse(FakeUuid.uuid(2), "::account-name::");

		assertEquals(FakeUuid.uuid(2), response.id());
		assertEquals("::account-name::", response.name());
	}

}
