package es.tatai.accounting.back.application.controller.transaction;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.domain.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class TransactionResponseMapperTest {

	@InjectMocks
	private TransactionResponseMapper mapper;

	@Test
	void given_input_then_map_values() {
		TransactionResponse response = this.mapper.map(
			new Transaction(FakeClock.date(7), "::text::", BigDecimal.valueOf(123.45))
		);

		assertEquals(
			new TransactionResponse(FakeClock.date(7), "::text::", BigDecimal.valueOf(123.45)),
			response
		);
	}

}

