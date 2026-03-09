package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionResponseMapperTest {

	@InjectMocks
	private TransactionResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		TransactionResponse response = this.mapper.map(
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
				FakeClock.dateTime(6)
			)
		);

		assertEquals(
			new TransactionResponse(
				FakeUuid.uuid(7),
				FakeClock.date(3),
				"::text::",
				BigDecimal.valueOf(99.50),
				FakeUuid.uuid(1),
				Optional.of(FakeUuid.uuid(2)),
				FakeUuid.uuid(4),
				FakeUuid.uuid(5),
				"::hash::",
				FakeClock.dateTime(6)
			), response
		);
	}

}
