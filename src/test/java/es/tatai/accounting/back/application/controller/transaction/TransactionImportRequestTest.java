package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.application.request.ProductOnRequest;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionImportRequestTest {

	@Test
	void given_values_then_return_them() {
		TransactionImportRequest request = new TransactionImportRequest()
			.setProduct(ProductOnRequest.available(new ProductBuilder().build(2)))
			.setFile("::file::");

		assertEquals(ProductOnRequest.available(new ProductBuilder().build(2)), request.getProduct());
		assertEquals("::file::", request.getFile());
	}

}

