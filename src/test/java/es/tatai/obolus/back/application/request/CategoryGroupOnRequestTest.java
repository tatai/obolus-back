package es.tatai.obolus.back.application.request;

import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class CategoryGroupOnRequestTest {

	@Test
	void given_an_available_value_then_return_it() {
		CategoryGroupOnRequest onRequest = CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(3));

		assertEquals(OnRequestStatus.AVAILABLE, onRequest.getStatus());
		assertEquals(new CategoryGroupBuilder().build(3), onRequest.get());
	}

	@Test
	void given_an_unavailable_value_then_return_status() {
		CategoryGroupOnRequest onRequest = CategoryGroupOnRequest.unavailable();

		assertEquals(OnRequestStatus.UNAVAILABLE, onRequest.getStatus());
		assertThrows(IllegalStateException.class, onRequest::get);
	}

	@Test
	void given_an_invalid_value_then_return_status() {
		CategoryGroupOnRequest onRequest = CategoryGroupOnRequest.invalid();

		assertEquals(OnRequestStatus.INVALID, onRequest.getStatus());
		assertThrows(IllegalStateException.class, onRequest::get);
	}

	@Test
	void given_a_null_then_return_status() {
		CategoryGroupOnRequest onRequest = CategoryGroupOnRequest.setNull();

		assertEquals(OnRequestStatus.NULL, onRequest.getStatus());
		assertThrows(IllegalStateException.class, onRequest::get);
	}

}
