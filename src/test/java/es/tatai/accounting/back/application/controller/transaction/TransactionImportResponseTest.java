package es.tatai.accounting.back.application.controller.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionImportResponseTest {

	@Test
	void given_values_then_return_them() {
		TransactionImportResponse response = new TransactionImportResponse(
			new TransactionDraftResponseBuilder().buildList(3)
		);

		assertEquals(new TransactionDraftResponseBuilder().buildList(3), response.transactions());
	}

}

