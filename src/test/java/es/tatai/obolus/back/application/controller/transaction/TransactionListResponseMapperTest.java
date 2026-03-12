package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionListResponseMapperTest {

	@InjectMocks
	private TransactionListResponseMapper mapper;

	@Mock
	private TransactionResponseMapper transactionResponseMapper;

	@Test
	void given_page_then_map_each_transaction() {
		Page<Transaction> page = new Page<>(
			Arrays.asList(
				new TransactionBuilder().build(3),
				new TransactionBuilder().build(7)
			),
			0, 1, 2L
		);

		this.mapper.map(page);

		verify(this.transactionResponseMapper).map(new TransactionBuilder().build(3));
		verify(this.transactionResponseMapper).map(new TransactionBuilder().build(7));
	}

	@Test
	void given_page_then_return_mapped_response() {
		when(this.transactionResponseMapper.map(any()))
			.thenReturn(new TransactionResponseBuilder().build(8))
			.thenReturn(new TransactionResponseBuilder().build(4));

		TransactionListResponse response = this.mapper.map(
			new Page<>(new TransactionBuilder().buildList(2), 1, 5, 48L)
		);

		assertEquals(
			new TransactionListResponse(
				Arrays.asList(
					new TransactionResponseBuilder().build(8),
					new TransactionResponseBuilder().build(4)
				),
				1,
				5,
				48L
			),
			response
		);
	}

}

