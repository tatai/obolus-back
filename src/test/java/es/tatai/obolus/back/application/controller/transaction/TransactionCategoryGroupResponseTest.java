package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionCategoryGroupResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionCategoryGroupResponse response = new TransactionCategoryGroupResponse(
			FakeUuid.uuid(3),
			"::category-group-name::"
		);

		assertEquals(FakeUuid.uuid(3), response.id());
		assertEquals("::category-group-name::", response.name());
	}

}
