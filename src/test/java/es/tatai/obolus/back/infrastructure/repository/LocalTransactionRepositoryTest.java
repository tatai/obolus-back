package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceDeleteException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.model.TransactionBuilder;
import es.tatai.obolus.back.domain.model.TransactionCategoryGroup;
import es.tatai.obolus.back.domain.model.TransactionCategoryMonthTotal;
import es.tatai.obolus.back.domain.model.TransactionCreateInput;
import es.tatai.obolus.back.domain.model.TransactionDraft;
import es.tatai.obolus.back.domain.model.TransactionDraftBuilder;
import es.tatai.obolus.back.domain.model.TransactionFilterBuilder;
import es.tatai.obolus.back.domain.model.TransactionNameGroup;
import es.tatai.obolus.back.domain.model.TransactionUpdateInput;
import es.tatai.obolus.back.domain.model.TransactionUpdateInputBuilder;
import es.tatai.obolus.back.domain.util.Sha256Hasher;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntity;
import es.tatai.obolus.back.infrastructure.entity.TransactionEntityBuilder;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryDeleteException;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import jakarta.persistence.Tuple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LocalTransactionRepositoryTest {

	@Nested
	class FindAll {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@Mock
		private TransactionMapper transactionMapper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				this.transactionMapper,
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(3).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_page_then_load_transactions() {
			when(this.transactionRepository.execute(any(), eq(TransactionEntity.class), any()))
				.thenReturn(List.of());

			this.repository.findAll(5, 2, new TransactionFilterBuilder().build(3));

			verify(this.transactionRepository).execute(any(), eq(TransactionEntity.class), any());
		}

		@Test
		void given_entities_when_loaded_then_map_transactions() {
			when(this.transactionRepository.execute(any(), eq(TransactionEntity.class), any()))
				.thenReturn(Arrays.asList(
					new TransactionEntityBuilder().build(5),
					new TransactionEntityBuilder().build(9)
				));

			this.repository.findAll(9, 3, new TransactionFilterBuilder().build(7));

			verify(this.transactionMapper).map(new TransactionEntityBuilder().build(5));
			verify(this.transactionMapper).map(new TransactionEntityBuilder().build(9));
		}

		@Test
		void given_transactions_then_return_them() {
			when(this.transactionRepository.execute(any(), eq(TransactionEntity.class), any()))
				.thenReturn(new TransactionEntityBuilder().buildList(3));
			when(this.transactionMapper.map(any()))
				.thenReturn(new TransactionBuilder().build(1))
				.thenReturn(new TransactionBuilder().build(2))
				.thenReturn(new TransactionBuilder().build(3));

			List<Transaction> result = this.repository.findAll(1, 10, new TransactionFilterBuilder().build(11));

			assertEquals(
				Arrays.asList(
					new TransactionBuilder().build(1),
					new TransactionBuilder().build(2),
					new TransactionBuilder().build(3)
				),
				result
			);
		}

		@Test
		void given_no_transactions_then_return_empty_list() {
			when(this.transactionRepository.execute(any(), eq(TransactionEntity.class), any()))
				.thenReturn(List.of());

			List<Transaction> result = this.repository.findAll(0, 10, new TransactionFilterBuilder().build(15));

			assertEquals(List.of(), result);
		}

	}

	@Nested
	class Count {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				mock(TransactionMapper.class),
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(6).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_filter_then_count_transactions() {
			when(this.transactionRepository.count(any())).thenReturn(42L);

			long result = this.repository.count(new TransactionFilterBuilder().build(4));

			assertEquals(42L, result);
		}

		@Test
		void given_filter_then_count_filtered_transactions() {
			when(this.transactionRepository.count(any())).thenReturn(7L);

			long result = this.repository.count(new TransactionFilterBuilder().build(8));

			assertEquals(7L, result);
		}

		@Test
		void given_no_transactions_then_return_zero() {
			when(this.transactionRepository.count(any())).thenReturn(0L);

			long result = this.repository.count(new TransactionFilterBuilder().build(12));

			assertEquals(0L, result);
		}

	}

	@Nested
	class Exist {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@Mock
		private Sha256Hasher sha256Hasher;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				mock(TransactionMapper.class),
				this.sha256Hasher,
				Clock.fixed(FakeClock.dateTime(8).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_draft_when_transaction_exists_then_return_true() {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.count(any())).thenReturn(1L);

			boolean result = this.repository.exist(new TransactionDraftBuilder().build(17));

			assertEquals(true, result);
		}

		@Test
		void given_draft_when_transaction_does_not_exist_then_return_false() {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.count(any())).thenReturn(0L);

			boolean result = this.repository.exist(new TransactionDraftBuilder().build(19));

			assertEquals(false, result);
		}

		@Test
		void given_draft_then_query_by_hash() {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.count(any())).thenReturn(0L);

			this.repository.exist(new TransactionDraftBuilder().build(21));

			verify(this.transactionRepository).count(any());
		}

		@Test
		void given_draft_then_hash_its_fields() {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.count(any())).thenReturn(0L);

			this.repository.exist(new TransactionDraft(
				Optional.of(FakeClock.date(23)),
				Optional.of("::text::"),
				Optional.of(BigDecimal.valueOf(15.0))
			));

			verify(this.sha256Hasher).hash(FakeClock.date(23).toString() + "::text::" + BigDecimal.valueOf(15.0)
				.toPlainString());
		}

	}

	@Nested
	class Find {

		private LocalTransactionRepository repository;

		@Mock
		private LocalTransactionRepositoryHelper localTransactionRepositoryHelper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				mock(Repository.class),
				this.localTransactionRepositoryHelper,
				mock(TransactionMapper.class),
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(9).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_id_when_transaction_exists_then_return_it() {
			when(this.localTransactionRepositoryHelper.find(any()))
				.thenReturn(Optional.of(new TransactionBuilder().build(4)));

			Optional<Transaction> result = this.repository.find(FakeUuid.uuid(4));

			assertEquals(Optional.of(new TransactionBuilder().build(4)), result);
		}

		@Test
		void given_id_when_transaction_does_not_exist_then_return_empty() {
			when(this.localTransactionRepositoryHelper.find(any())).thenReturn(Optional.empty());

			Optional<Transaction> result = this.repository.find(FakeUuid.uuid(6));

			assertEquals(Optional.empty(), result);
		}

	}

	@Nested
	class IsValid {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				mock(TransactionMapper.class),
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(11).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_existing_id_then_return_true() {
			when(this.transactionRepository.count(any())).thenReturn(1L);

			assertEquals(true, this.repository.isValid(FakeUuid.uuid(9)));
		}

		@Test
		void given_non_existing_id_then_return_false() {
			when(this.transactionRepository.count(any())).thenReturn(0L);

			assertEquals(false, this.repository.isValid(FakeUuid.uuid(11)));
		}

	}

	@Nested
	class Update {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@Mock
		private LocalTransactionRepositoryHelper localTransactionRepositoryHelper;

		@Mock
		private Sha256Hasher sha256Hasher;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				this.localTransactionRepositoryHelper,
				mock(TransactionMapper.class),
				this.sha256Hasher,
				Clock.fixed(FakeClock.dateTime(2).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.update(any(), eq(TransactionEntity.class))).thenReturn(1);
			when(this.localTransactionRepositoryHelper.find(any()))
				.thenReturn(Optional.of(new TransactionBuilder().build(5)));

			this.repository.update(
				FakeUuid.uuid(1), new TransactionUpdateInput(
					FakeClock.date(3), "::text::", BigDecimal.valueOf(30.00),
					FakeUuid.uuid(6), Optional.of(FakeUuid.uuid(7)), FakeUuid.uuid(8), FakeUuid.uuid(9),
					Optional.of("::comment::")
				)
			);

			verify(this.transactionRepository).update(any(), eq(TransactionEntity.class));
		}

		@Test
		void given_input_then_hash_its_date_text_and_amount() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.update(any(), eq(TransactionEntity.class))).thenReturn(1);
			when(this.localTransactionRepositoryHelper.find(any()))
				.thenReturn(Optional.of(new TransactionBuilder().build(5)));

			this.repository.update(
				FakeUuid.uuid(1), new TransactionUpdateInput(
					FakeClock.date(3), "::text::", BigDecimal.valueOf(30.00),
					FakeUuid.uuid(6), Optional.of(FakeUuid.uuid(7)), FakeUuid.uuid(8), FakeUuid.uuid(9),
					Optional.empty()
				)
			);

			verify(this.sha256Hasher).hash(FakeClock.date(3).toString() + "::text::" + BigDecimal.valueOf(30.00)
				.toPlainString());
		}

		@Test
		void given_updated_entity_when_found_then_return_mapped_transaction() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.update(any(), eq(TransactionEntity.class))).thenReturn(1);
			when(this.localTransactionRepositoryHelper.find(any()))
				.thenReturn(Optional.of(new TransactionBuilder().build(13)));

			Transaction result = this.repository.update(
				FakeUuid.uuid(1),
				new TransactionUpdateInputBuilder().build(4)
			);

			assertEquals(new TransactionBuilder().build(13), result);
		}

		@Test
		void given_input_when_no_rows_affected_then_expect_exception() throws QueryExecuteException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.update(any(), eq(TransactionEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class, () ->
					this.repository.update(FakeUuid.uuid(1), new TransactionUpdateInputBuilder().build(7))
			);
		}

		@Test
		void given_input_when_query_fails_then_expect_exception() throws QueryExecuteException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");
			when(this.transactionRepository.update(any(), eq(TransactionEntity.class)))
				.thenThrow(QueryExecuteException.class);

			assertThrows(
				ResourceUpdateException.class, () ->
					this.repository.update(FakeUuid.uuid(1), new TransactionUpdateInputBuilder().build(11))
			);
		}

	}

	@Nested
	class Delete {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				mock(TransactionMapper.class),
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(13).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_id_then_delete_transaction() throws ResourceDeleteException, ResourceNotAvailableException, QueryDeleteException {
			when(this.transactionRepository.delete(any(), eq(TransactionEntity.class))).thenReturn(1);

			this.repository.delete(FakeUuid.uuid(3));

			verify(this.transactionRepository).delete(any(), eq(TransactionEntity.class));
		}

		@Test
		void given_query_delete_exception_then_throw_resource_delete_exception() throws QueryDeleteException {
			when(this.transactionRepository.delete(any(), eq(TransactionEntity.class)))
				.thenThrow(new QueryDeleteException(new RuntimeException()));

			assertThrows(ResourceDeleteException.class, () -> this.repository.delete(FakeUuid.uuid(6)));
		}

		@Test
		void given_no_affected_rows_then_throw_resource_not_available_exception() throws QueryDeleteException {
			when(this.transactionRepository.delete(any(), eq(TransactionEntity.class))).thenReturn(0);

			assertThrows(ResourceNotAvailableException.class, () -> this.repository.delete(FakeUuid.uuid(14)));
		}

	}

	@Nested
	class FindTrainingNames {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				mock(TransactionMapper.class),
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(4).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				3,
				1
			);
		}

		@Test
		void given_transactions_then_return_name_groups() {
			Tuple tupleWithPlace = mock(Tuple.class);
			when(tupleWithPlace.get(0, String.class)).thenReturn("::text-a::");
			when(tupleWithPlace.get(1, UUID.class)).thenReturn(FakeUuid.uuid(3));
			when(tupleWithPlace.get(2, UUID.class)).thenReturn(FakeUuid.uuid(8));
			when(tupleWithPlace.get(3, Long.class)).thenReturn(1L);

			Tuple tupleWithoutPlace = mock(Tuple.class);
			when(tupleWithoutPlace.get(0, String.class)).thenReturn("::text-b::");
			when(tupleWithoutPlace.get(1, UUID.class)).thenReturn(FakeUuid.uuid(6));
			when(tupleWithoutPlace.get(2, UUID.class)).thenReturn(null);
			when(tupleWithoutPlace.get(3, Long.class)).thenReturn(1L);

			when(this.transactionRepository.execute(any())).thenReturn(List.of(tupleWithPlace, tupleWithoutPlace));

			List<TransactionNameGroup> result = this.repository.findTrainingNames();

			assertEquals(
				List.of(
					new TransactionNameGroup("::text-a::", FakeUuid.uuid(3), Optional.of(FakeUuid.uuid(8))),
					new TransactionNameGroup("::text-b::", FakeUuid.uuid(6), Optional.empty())
				),
				result
			);
		}

		@Test
		void given_count_below_max_then_return_that_many_copies() {
			Tuple tuple = mock(Tuple.class);
			when(tuple.get(0, String.class)).thenReturn("::text::");
			when(tuple.get(1, UUID.class)).thenReturn(FakeUuid.uuid(1));
			when(tuple.get(2, UUID.class)).thenReturn(FakeUuid.uuid(2));
			when(tuple.get(3, Long.class)).thenReturn(2L);

			when(this.transactionRepository.execute(any())).thenReturn(List.of(tuple));

			List<TransactionNameGroup> result = this.repository.findTrainingNames();

			TransactionNameGroup expectedGroup = new TransactionNameGroup("::text::", FakeUuid.uuid(1), Optional.of(FakeUuid.uuid(2)));
			assertEquals(List.of(expectedGroup, expectedGroup), result);
		}

		@Test
		void given_count_above_max_then_return_max_copies() {
			Tuple tuple = mock(Tuple.class);
			when(tuple.get(0, String.class)).thenReturn("::text::");
			when(tuple.get(1, UUID.class)).thenReturn(FakeUuid.uuid(1));
			when(tuple.get(2, UUID.class)).thenReturn(FakeUuid.uuid(2));
			when(tuple.get(3, Long.class)).thenReturn(10L);

			when(this.transactionRepository.execute(any())).thenReturn(List.of(tuple));

			List<TransactionNameGroup> result = this.repository.findTrainingNames();

			TransactionNameGroup expectedGroup = new TransactionNameGroup("::text::", FakeUuid.uuid(1), Optional.of(FakeUuid.uuid(2)));
			assertEquals(Collections.nCopies(3, expectedGroup), result);
		}

	}

	@Nested
	class FindTrainingCategories {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				mock(TransactionMapper.class),
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(5).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				1,
				3
			);
		}

		@Test
		void given_transactions_then_return_category_groups() {
			Tuple tuple1 = mock(Tuple.class);
			when(tuple1.get(0, UUID.class)).thenReturn(FakeUuid.uuid(2));
			when(tuple1.get(1, UUID.class)).thenReturn(FakeUuid.uuid(9));
			when(tuple1.get(2, Long.class)).thenReturn(1L);

			Tuple tuple2 = mock(Tuple.class);
			when(tuple2.get(0, UUID.class)).thenReturn(FakeUuid.uuid(5));
			when(tuple2.get(1, UUID.class)).thenReturn(FakeUuid.uuid(11));
			when(tuple2.get(2, Long.class)).thenReturn(1L);

			when(this.transactionRepository.execute(any())).thenReturn(List.of(tuple1, tuple2));

			List<TransactionCategoryGroup> result = this.repository.findTrainingCategories();

			assertEquals(
				List.of(
					new TransactionCategoryGroup(FakeUuid.uuid(2), FakeUuid.uuid(9)),
					new TransactionCategoryGroup(FakeUuid.uuid(5), FakeUuid.uuid(11))
				),
				result
			);
		}

		@Test
		void given_count_below_max_then_return_that_many_copies() {
			Tuple tuple = mock(Tuple.class);
			when(tuple.get(0, UUID.class)).thenReturn(FakeUuid.uuid(3));
			when(tuple.get(1, UUID.class)).thenReturn(FakeUuid.uuid(7));
			when(tuple.get(2, Long.class)).thenReturn(2L);

			when(this.transactionRepository.execute(any())).thenReturn(List.of(tuple));

			List<TransactionCategoryGroup> result = this.repository.findTrainingCategories();

			TransactionCategoryGroup expectedGroup = new TransactionCategoryGroup(FakeUuid.uuid(3), FakeUuid.uuid(7));
			assertEquals(List.of(expectedGroup, expectedGroup), result);
		}

		@Test
		void given_count_above_max_then_return_max_copies() {
			Tuple tuple = mock(Tuple.class);
			when(tuple.get(0, UUID.class)).thenReturn(FakeUuid.uuid(3));
			when(tuple.get(1, UUID.class)).thenReturn(FakeUuid.uuid(7));
			when(tuple.get(2, Long.class)).thenReturn(10L);

			when(this.transactionRepository.execute(any())).thenReturn(List.of(tuple));

			List<TransactionCategoryGroup> result = this.repository.findTrainingCategories();

			TransactionCategoryGroup expectedGroup = new TransactionCategoryGroup(FakeUuid.uuid(3), FakeUuid.uuid(7));
			assertEquals(Collections.nCopies(3, expectedGroup), result);
		}

	}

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
				mock(LocalTransactionRepositoryHelper.class),
				this.transactionMapper,
				this.sha256Hasher,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			when(this.sha256Hasher.hash(any())).thenReturn("::hash::");

			this.repository.create(new TransactionCreateInput(
				FakeClock.date(1), "::text::", BigDecimal.valueOf(42.50),
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5),
				Optional.of("::comment::")
			));

			verify(this.transactionRepository).insert(
				new TransactionEntity()
					.setDate(FakeClock.date(1))
					.setText("::text::")
					.setAmount(BigDecimal.valueOf(42.50))
					.setMerchantId(FakeUuid.uuid(2))
					.setPlaceId(FakeUuid.uuid(3))
					.setComment("::comment::")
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
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5),
				Optional.of("::comment::")
			));

			verify(this.sha256Hasher).hash(FakeClock.date(1).toString() + "::text::" + BigDecimal.valueOf(42.50)
				.toPlainString());
		}

		@Test
		void given_input_when_entity_is_created_then_map_transaction() throws ResourceCreateException, QueryInsertException {
			when(this.transactionRepository.insert(any())).thenReturn(new TransactionEntityBuilder().build(3));

			this.repository.create(new TransactionCreateInput(
				FakeClock.date(1), "::text::", BigDecimal.valueOf(5.51),
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5),
				Optional.empty()
			));

			verify(this.transactionMapper).map(new TransactionEntityBuilder().build(3));
		}

		@Test
		void given_entity_when_transaction_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			when(this.transactionRepository.insert(any())).thenReturn(new TransactionEntityBuilder().build(2));
			when(this.transactionMapper.map(any())).thenReturn(new TransactionBuilder().build(7));

			Transaction transaction = this.repository.create(new TransactionCreateInput(
				FakeClock.date(1), "::text::", BigDecimal.valueOf(6.89),
				FakeUuid.uuid(2), Optional.of(FakeUuid.uuid(3)), FakeUuid.uuid(4), FakeUuid.uuid(5),
				Optional.of("::comment::")
			));

			assertEquals(new TransactionBuilder().build(7), transaction);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.transactionRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(
				ResourceCreateException.class, () ->
					this.repository.create(new TransactionCreateInput(
						FakeClock.date(1), "::text::", BigDecimal.valueOf(2.45),
						FakeUuid.uuid(2), Optional.empty(), FakeUuid.uuid(4), FakeUuid.uuid(5),
						Optional.empty()
					))
			);
		}

	}

	@Nested
	class AggregateCategoryTotalsByMonth {

		private LocalTransactionRepository repository;

		@Mock
		private Repository<TransactionEntity> transactionRepository;

		@BeforeEach
		void setUp() {
			this.repository = new LocalTransactionRepository(
				this.transactionRepository,
				mock(LocalTransactionRepositoryHelper.class),
				mock(TransactionMapper.class),
				mock(Sha256Hasher.class),
				Clock.fixed(FakeClock.dateTime(6).toInstant(ZoneOffset.UTC), ZoneId.of("UTC")),
				0,
				0
			);
		}

		@Test
		void given_date_range_then_return_aggregated_totals() {
			Tuple tuple1 = mock(Tuple.class);
			when(tuple1.get(0, UUID.class)).thenReturn(FakeUuid.uuid(5));
			when(tuple1.get(1, Integer.class)).thenReturn(2024);
			when(tuple1.get(2, Integer.class)).thenReturn(3);
			when(tuple1.get(3, BigDecimal.class)).thenReturn(BigDecimal.valueOf(450.00));

			Tuple tuple2 = mock(Tuple.class);
			when(tuple2.get(0, UUID.class)).thenReturn(FakeUuid.uuid(11));
			when(tuple2.get(1, Integer.class)).thenReturn(2024);
			when(tuple2.get(2, Integer.class)).thenReturn(6);
			when(tuple2.get(3, BigDecimal.class)).thenReturn(BigDecimal.valueOf(980.00));

			when(this.transactionRepository.execute(any())).thenReturn(List.of(tuple1, tuple2));

			List<TransactionCategoryMonthTotal> result = this.repository.aggregateCategoryTotalsByMonth(
				LocalDate.of(2024, 1, 1),
				LocalDate.of(2025, 1, 1)
			);

			assertEquals(
				List.of(
					new TransactionCategoryMonthTotal(FakeUuid.uuid(5), 2024, 3, BigDecimal.valueOf(450.00)),
					new TransactionCategoryMonthTotal(FakeUuid.uuid(11), 2024, 6, BigDecimal.valueOf(980.00))
				),
				result
			);
		}

		@Test
		void given_empty_result_then_return_empty_list() {
			when(this.transactionRepository.execute(any())).thenReturn(List.of());

			List<TransactionCategoryMonthTotal> result = this.repository.aggregateCategoryTotalsByMonth(
				LocalDate.of(2023, 6, 1),
				LocalDate.of(2024, 6, 1)
			);

			assertEquals(List.of(), result);
		}

	}

}
