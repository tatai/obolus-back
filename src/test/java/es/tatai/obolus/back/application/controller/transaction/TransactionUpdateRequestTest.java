package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionUpdateRequestTest {

	@Test
	void given_input_then_store_values() {
		TransactionUpdateRequest request = new TransactionUpdateRequest()
			.setDate(FakeClock.date(4))
			.setText("::text::")
			.setAmount(BigDecimal.valueOf(55.25))
			.setMerchantId(FakeUuid.uuid(10))
			.setPlaceId(FakeUuid.uuid(11))
			.setProductId(FakeUuid.uuid(12))
			.setCategoryId(FakeUuid.uuid(13))
			.setComment("::comment::");

		assertEquals(FakeClock.date(4), request.getDate());
		assertEquals("::text::", request.getText());
		assertEquals(BigDecimal.valueOf(55.25), request.getAmount());
		assertEquals(FakeUuid.uuid(10), request.getMerchantId());
		assertEquals(Optional.of(FakeUuid.uuid(11)), request.getPlaceId());
		assertEquals(FakeUuid.uuid(12), request.getProductId());
		assertEquals(FakeUuid.uuid(13), request.getCategoryId());
		assertEquals(Optional.of("::comment::"), request.getComment());
	}

	@Test
	void given_input_when_optional_values_are_not_set_then_return_empty() {
		TransactionUpdateRequest request = new TransactionUpdateRequestBuilder().build(6)
			.setPlaceId(null)
			.setComment(null);

		assertEquals(Optional.empty(), request.getPlaceId());
		assertEquals(Optional.empty(), request.getComment());
	}

}
