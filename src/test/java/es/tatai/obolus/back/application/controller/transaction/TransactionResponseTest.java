package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionResponseTest {

	@Test
	void given_input_then_store_values() {
		TransactionResponse response = new TransactionResponse(
			FakeUuid.uuid(4),
			FakeClock.date(6),
			"::text::",
			BigDecimal.valueOf(99.50),
			new TransactionMerchantResponse(FakeUuid.uuid(9), "::merchant::"),
			Optional.of(new TransactionPlaceResponse(FakeUuid.uuid(2), "::place::")),
			new TransactionProductResponse(
				FakeUuid.uuid(7),
				"::product::",
				new TransactionAccountResponse(FakeUuid.uuid(3), "::account::")
			),
			new TransactionCategoryResponse(
				FakeUuid.uuid(5),
				"::category::",
				new TransactionCategoryGroupResponse(FakeUuid.uuid(9), "::category-group::")
			),
			Optional.of("::comment::")
		);

		assertEquals(FakeUuid.uuid(4), response.id());
		assertEquals(FakeClock.date(6), response.date());
		assertEquals("::text::", response.text());
		assertEquals(BigDecimal.valueOf(99.50), response.amount());
		assertEquals(new TransactionMerchantResponse(FakeUuid.uuid(9), "::merchant::"), response.merchant());
		assertEquals(Optional.of(new TransactionPlaceResponse(FakeUuid.uuid(2), "::place::")), response.place());
		assertEquals(
			new TransactionProductResponse(
				FakeUuid.uuid(7),
				"::product::",
				new TransactionAccountResponse(FakeUuid.uuid(3), "::account::")
			), response.product()
		);
		assertEquals(
			new TransactionCategoryResponse(
				FakeUuid.uuid(5),
				"::category::",
				new TransactionCategoryGroupResponse(FakeUuid.uuid(9), "::category-group::")
			), response.category()
		);
		assertEquals(Optional.of("::comment::"), response.comment());
	}

}
