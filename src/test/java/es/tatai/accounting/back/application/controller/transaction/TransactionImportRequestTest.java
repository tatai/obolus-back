package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionImportRequestTest {

	@Test
	void given_values_then_return_them() {
		TransactionImportRequest request = new TransactionImportRequest()
			.setProductId(FakeUuid.uuid(5))
			.setFile("::file::");

		assertEquals(FakeUuid.uuid(5), request.getProductId());
		assertEquals("::file::", request.getFile());
	}

}

