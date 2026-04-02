package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionCategoryResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionCategoryResponse response = new TransactionCategoryResponse(
			FakeUuid.uuid(5),
			"::category-name::",
			new TransactionCategoryGroupResponse(FakeUuid.uuid(9), "::category-group-name::")
		);

		assertEquals(FakeUuid.uuid(5), response.id());
		assertEquals("::category-name::", response.name());
		assertEquals(
			new TransactionCategoryGroupResponse(FakeUuid.uuid(9), "::category-group-name::"),
			response.categoryGroup()
		);
	}

}
