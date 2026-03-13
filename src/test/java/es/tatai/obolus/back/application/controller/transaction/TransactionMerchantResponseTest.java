package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionMerchantResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionMerchantResponse response = new TransactionMerchantResponse(FakeUuid.uuid(3), "::merchant-name::");

		assertEquals(FakeUuid.uuid(3), response.id());
		assertEquals("::merchant-name::", response.name());
	}

}
