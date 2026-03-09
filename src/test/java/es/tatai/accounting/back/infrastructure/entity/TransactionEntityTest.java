package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionEntityTest {

	@Test
	void given_input_then_store_values() {
		TransactionEntity entity = new TransactionEntity()
			.setId(FakeUuid.uuid(1))
			.setDate(FakeClock.date(2))
			.setText("::text::")
			.setAmount(BigDecimal.valueOf(99.50))
			.setMerchantId(FakeUuid.uuid(3))
			.setPlaceId(FakeUuid.uuid(4))
			.setProductId(FakeUuid.uuid(5))
			.setCategoryId(FakeUuid.uuid(6))
			.setHash("::hash::")
			.setCreatedAt(FakeClock.dateTime(7));

		assertEquals(FakeUuid.uuid(1), entity.getId());
		assertEquals(FakeClock.date(2), entity.getDate());
		assertEquals("::text::", entity.getText());
		assertEquals(BigDecimal.valueOf(99.50), entity.getAmount());
		assertEquals(FakeUuid.uuid(3), entity.getMerchantId());
		assertEquals(Optional.of(FakeUuid.uuid(4)), entity.getPlaceId());
		assertEquals(FakeUuid.uuid(5), entity.getProductId());
		assertEquals(FakeUuid.uuid(6), entity.getCategoryId());
		assertEquals("::hash::", entity.getHash());
		assertEquals(FakeClock.dateTime(7), entity.getCreatedAt());
	}

	@Test
	void given_no_place_then_return_empty() {
		TransactionEntity entity = new TransactionEntity();

		assertEquals(Optional.empty(), entity.getPlaceId());
	}

}
