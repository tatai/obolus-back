package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionBuilder;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntityBuilder;
import es.tatai.tools.database_query.Repository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalTransactionRepositoryHelperTest {

	@InjectMocks
	private LocalTransactionRepositoryHelper repositoryHelper;

	@Mock
	private Repository<TransactionEntity> transactionRepository;

	@Mock
	private TransactionMapper transactionMapper;

	@Test
	void given_input_then_load_entity() {
		this.repositoryHelper.find(FakeUuid.uuid(4));

		verify(this.transactionRepository).fetchOne(any(), eq(TransactionEntity.class));
	}

	@Test
	void given_id_when_entity_is_available_then_create_transaction() {
		when(this.transactionRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new TransactionEntityBuilder().build(7)));

		this.repositoryHelper.find(FakeUuid.uuid(9));

		verify(this.transactionMapper).map(new TransactionEntityBuilder().build(7));
	}

	@Test
	void given_entity_when_transaction_is_ready_then_return_it() {
		when(this.transactionRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new TransactionEntityBuilder().build(3)));
		when(this.transactionMapper.map(any())).thenReturn(new TransactionBuilder().build(6));

		Optional<Transaction> transaction = this.repositoryHelper.find(FakeUuid.uuid(11));

		assertEquals(Optional.of(new TransactionBuilder().build(6)), transaction);
	}

	@Test
	void given_id_when_entity_is_not_available_then_return_empty() {
		assertEquals(Optional.empty(), this.repositoryHelper.find(FakeUuid.uuid(2)));
	}

}
