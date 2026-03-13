package es.tatai.obolus.back.application.controller.transaction;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionListResponseTest {

	@Test
	void given_input_then_return_them() {
		List<TransactionResponse> transactions = new TransactionResponseBuilder().buildList(2);

		TransactionListResponse response = new TransactionListResponse(
			transactions,
			2,
			5,
			48L
		);

		assertEquals(transactions, response.transactions());
		assertEquals(2, response.page());
		assertEquals(5, response.totalPages());
		assertEquals(48L, response.totalItems());
	}

}

