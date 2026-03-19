package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionMapperTest {

	@InjectMocks
	private TransactionMapper mapper;

	@Test
	void given_input_then_map_values() {
		Transaction transaction = this.mapper.map(
			new TransactionEntity()
				.setId(FakeUuid.uuid(7))
				.setDate(FakeClock.date(3))
				.setText("::text::")
				.setAmount(BigDecimal.valueOf(99.50))
				.setMerchantId(FakeUuid.uuid(1))
				.setPlaceId(FakeUuid.uuid(2))
				.setComment("::comment::")
				.setProductId(FakeUuid.uuid(4))
				.setCategoryId(FakeUuid.uuid(5))
				.setHash("::hash::")
				.setCreatedAt(FakeClock.dateTime(6))
		);

		assertEquals(
			new Transaction(
				FakeUuid.uuid(7),
				FakeClock.date(3),
				"::text::",
				BigDecimal.valueOf(99.50),
				FakeUuid.uuid(1),
				Optional.of(FakeUuid.uuid(2)),
				FakeUuid.uuid(4),
				FakeUuid.uuid(5),
				"::hash::",
				FakeClock.dateTime(6),
				Optional.of("::comment::")
			), transaction
		);
	}

	@Test
	void given_entity_without_place_then_map_empty_optional() {
		Transaction transaction = this.mapper.map(
			new TransactionEntity()
				.setId(FakeUuid.uuid(7))
				.setDate(FakeClock.date(3))
				.setText("::text::")
				.setAmount(BigDecimal.valueOf(99.50))
				.setMerchantId(FakeUuid.uuid(1))
				.setProductId(FakeUuid.uuid(4))
				.setCategoryId(FakeUuid.uuid(5))
				.setHash("::hash::")
				.setCreatedAt(FakeClock.dateTime(6))
		);

		assertEquals(Optional.empty(), transaction.placeId());
	}

	@Test
	void given_entity_without_comment_then_map_empty_optional() {
		Transaction transaction = this.mapper.map(
			new TransactionEntity()
				.setId(FakeUuid.uuid(9))
				.setDate(FakeClock.date(4))
				.setText("::text::")
				.setAmount(BigDecimal.valueOf(15.00))
				.setMerchantId(FakeUuid.uuid(6))
				.setProductId(FakeUuid.uuid(8))
				.setCategoryId(FakeUuid.uuid(11))
				.setHash("::hash::")
				.setCreatedAt(FakeClock.dateTime(2))
		);

		assertEquals(Optional.empty(), transaction.comment());
	}

}
