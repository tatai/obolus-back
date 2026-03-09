package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionCreateRequestTest {

	@Test
	void given_input_then_store_values() {
		TransactionCreateRequest request = new TransactionCreateRequest()
			.setDate(FakeClock.date(1))
			.setText("::text::")
			.setAmount(BigDecimal.valueOf(42.50))
			.setMerchantId(FakeUuid.uuid(2))
			.setPlaceId(FakeUuid.uuid(3))
			.setProductId(FakeUuid.uuid(4))
			.setCategoryId(FakeUuid.uuid(5));

		assertEquals(FakeClock.date(1), request.getDate());
		assertEquals("::text::", request.getText());
		assertEquals(BigDecimal.valueOf(42.50), request.getAmount());
		assertEquals(FakeUuid.uuid(2), request.getMerchantId());
		assertEquals(Optional.of(FakeUuid.uuid(3)), request.getPlaceId());
		assertEquals(FakeUuid.uuid(4), request.getProductId());
		assertEquals(FakeUuid.uuid(5), request.getCategoryId());
	}

	@Test
	void given_no_place_then_return_empty() {
		assertEquals(Optional.empty(), new TransactionCreateRequest().getPlaceId());
	}

}
