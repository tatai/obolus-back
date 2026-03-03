package es.tatai.accounting.back.application.request;

import es.tatai.accounting.back.domain.model.ProductBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class ProductOnRequestTest {

	@Test
	void given_an_available_value_then_return_it() {
		ProductOnRequest onRequest = ProductOnRequest.available(new ProductBuilder().build(8));

		assertEquals(OnRequestStatus.AVAILABLE, onRequest.getStatus());
		assertEquals(new ProductBuilder().build(8), onRequest.get());
	}

	@Test
	void given_an_unavailable_value_then_return_status() {
		ProductOnRequest onRequest = ProductOnRequest.unavailable();

		assertEquals(OnRequestStatus.UNAVAILABLE, onRequest.getStatus());
		assertThrows(IllegalStateException.class, onRequest::get);
	}

	@Test
	void given_an_invalid_value_then_return_status() {
		ProductOnRequest onRequest = ProductOnRequest.invalid();

		assertEquals(OnRequestStatus.INVALID, onRequest.getStatus());
		assertThrows(IllegalStateException.class, onRequest::get);
	}

	@Test
	void given_a_null_then_return_status() {
		ProductOnRequest onRequest = ProductOnRequest.setNull();

		assertEquals(OnRequestStatus.NULL, onRequest.getStatus());
		assertThrows(IllegalStateException.class, onRequest::get);
	}

}