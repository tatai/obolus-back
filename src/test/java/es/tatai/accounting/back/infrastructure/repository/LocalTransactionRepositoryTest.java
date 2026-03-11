package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.model.Transaction;
import es.tatai.accounting.back.domain.model.TransactionBuilder;
import es.tatai.accounting.back.domain.model.TransactionCreateInput;
import es.tatai.accounting.back.domain.util.Sha256Hasher;
import es.tatai.accounting.back.infrastructure.entity.TransactionEntity;
import es.tatai.accounting.back.infrastructure.entity.TransactionEntityBuilder;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryInsertException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalTransactionRepositoryTest {

	@Nested
	class Create {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@Mock
		private TransactionMapper transactionMapper;

		@Mock
		private Sha256Hasher sha256Hasher;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				this.transactionMapper,
				this.sha256Hasher,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC"))
			);
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");

			this.repository.create(new TransactionCreateInput(
				FakeClock.date(1), "::text::", BigDecimal.valueOf(42.50),
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5)
			));

			verify(this.transactionRepository).insert(
				new TransactionEntity()
					.setDate(FakeClock.date(1))
					.setText("::text::")
					.setAmount(BigDecimal.valueOf(42.50))
					.setMerchantId(FakeUuid.uuid(2))
					.setPlaceId(FakeUuid.uuid(3))
					.setProductId(FakeUuid.uuid(4))
					.setCategoryId(FakeUuid.uuid(5))
					.setHash("::hash::")
					.setCreatedAt(FakeClock.dateTime(7))
			);
		}

		@Test
		void given_input_then_hash_it() throws ResourceCreateException, QueryInsertException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");

			this.repository.create(new TransactionCreateInput(
				FakeClock.date(1), "::text::", BigDecimal.valueOf(42.50),
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5)
			));

			verify(this.sha256Hasher).hash(FakeClock.date(1).toString() + "::text::" + BigDecimal.valueOf(42.50)
				.toPlainString());
		}

		@Test
		void given_input_when_entity_is_created_then_map_transaction() throws ResourceCreateException, QueryInsertException {
			when(this.transactionRepository.insert(any())).thenReturn(new TransactionEntityBuilder().build(3));

			this.repository.create(new TransactionCreateInput(
				FakeClock.date(1), "::text::", BigDecimal.valueOf(10.00),
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5)
			));

			verify(this.transactionMapper).map(new TransactionEntityBuilder().build(3));
		}

		@Test
		void given_entity_when_transaction_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			when(this.transactionRepository.insert(any())).thenReturn(new TransactionEntityBuilder().build(2));
			when(this.transactionMapper.map(any())).thenReturn(new TransactionBuilder().build(7));

			Transaction transaction = this.repository.create(new TransactionCreateInput(
				FakeClock.date(1), "::text::", BigDecimal.valueOf(10.00),
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5)
			));

			assertEquals(new TransactionBuilder().build(7), transaction);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.transactionRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(
				ResourceCreateException.class, () ->
					this.repository.create(new TransactionCreateInput(
						FakeClock.date(1), "::text::", BigDecimal.valueOf(10.00),
						FakeUuid.uuid(2), Optional.empty(), FakeUuid.uuid(4), FakeUuid.uuid(5)
					))
			);
		}

	}

}
