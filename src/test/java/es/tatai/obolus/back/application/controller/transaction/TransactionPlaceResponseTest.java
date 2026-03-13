package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionPlaceResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionPlaceResponse response = new TransactionPlaceResponse(FakeUuid.uuid(6), "::place-name::");

		assertEquals(FakeUuid.uuid(6), response.id());
		assertEquals("::place-name::", response.name());
	}

}
