package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.TestTuple;
import es.tatai.accounting.back.TupleBuilder;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntityBuilder;
import es.tatai.accounting.back.infrastructure.entity.ProductEntity;
import es.tatai.accounting.back.infrastructure.entity.ProductEntityBuilder;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalProductRepositoryTest {

	@Nested
	class FindAll {

		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private ProductMapper productMapper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalProductRepository(
				this.productRepository,
				null,
				this.productMapper,
				null
			);
		}

		@Test
		void given_input_then_load_products() {
			this.repository.findAll();

			verify(this.productRepository).execute(any());
		}

		@Test
		void given_input_when_tuples_are_loaded_then_create_products() {
			when(this.productRepository.execute(any())).thenReturn(
				Arrays.asList(
					new TestTuple(
						Arrays.asList(
							new ProductEntityBuilder().build(2),
							new AccountEntityBuilder().build(6)
						)
					),
					new TestTuple(
						Arrays.asList(
							new ProductEntityBuilder().build(3),
							new AccountEntityBuilder().build(4)
						)
					)
				)
			);

			this.repository.findAll();

			verify(this.productMapper).map(new ProductEntityBuilder().build(2), new AccountEntityBuilder().build(6));
			verify(this.productMapper).map(new ProductEntityBuilder().build(3), new AccountEntityBuilder().build(4));
		}

		@Test
		void given_products_then_return_them() {
			when(this.productRepository.execute(any())).thenReturn(new TupleBuilder().buildList(2));
			when(this.productMapper.map(any(), any()))
				.thenReturn(new ProductBuilder().build(8))
				.thenReturn(new ProductBuilder().build(5));

			List<Product> products = this.repository.findAll();

			assertEquals(
				Arrays.asList(
					new ProductBuilder().build(8),
					new ProductBuilder().build(5)
				),
				products
			);
		}
	}

	@Nested
	class Find {

		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private ProductMapper productMapper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalProductRepository(
				this.productRepository,
				null,
				this.productMapper,
				null
			);
		}

		@Test
		void given_id_then_load_product() {
			this.repository.find(FakeUuid.uuid(6));

			verify(this.productRepository).execute(any());
		}

		@Test
		void given_id_when_product_is_found_then_map_it() {
			when(this.productRepository.execute(any())).thenReturn(
				List.of(
					new TestTuple(
						Arrays.asList(
							new ProductEntityBuilder().build(7),
							new AccountEntityBuilder().build(5)
						)
					)
				)
			);
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(3));

			this.repository.find(FakeUuid.uuid(6));

			verify(this.productMapper).map(new ProductEntityBuilder().build(7), new AccountEntityBuilder().build(5));
		}

		@Test
		void given_id_when_product_is_found_then_return_it() {
			when(this.productRepository.execute(any())).thenReturn(List.of(new TupleBuilder().build(1)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(7));

			Optional<Product> product = this.repository.find(FakeUuid.uuid(6));

			assertEquals(Optional.of(new ProductBuilder().build(7)), product);
		}

		@Test
		void given_id_when_product_is_not_found_then_return_empty() {
			when(this.productRepository.execute(any())).thenReturn(List.of());

			Optional<Product> product = this.repository.find(FakeUuid.uuid(6));

			assertEquals(Optional.empty(), product);
		}
	}

	@Nested
	class Create {

		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private Repository<AccountEntity> accountRepository;

		@Mock
		private ProductMapper productMapper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalProductRepository(
				this.productRepository,
				this.accountRepository,
				this.productMapper,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC"))
			);
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			when(this.productRepository.insert(any())).thenReturn(new ProductEntityBuilder().build(3));
			when(this.accountRepository.fetchOne(any(), eq(AccountEntity.class)))
				.thenReturn(Optional.of(new AccountEntityBuilder().build(5)));

			this.repository.create("::name::", FakeUuid.uuid(5));

			verify(this.productRepository).insert(
				new ProductEntity()
					.setName("::name::")
					.setAccountId(FakeUuid.uuid(5))
					.setCreatedAt(FakeClock.dateTime(7))
			);
		}

		@Test
		void given_input_when_entity_is_created_then_load_account() throws ResourceCreateException, QueryInsertException {
			when(this.productRepository.insert(any())).thenReturn(new ProductEntityBuilder().build(3));
			when(this.accountRepository.fetchOne(any(), eq(AccountEntity.class)))
				.thenReturn(Optional.of(new AccountEntityBuilder().build(5)));

			this.repository.create("::name::", FakeUuid.uuid(5));

			verify(this.accountRepository).fetchOne(any(), eq(AccountEntity.class));
		}

		@Test
		void given_input_when_account_is_loaded_then_create_product() throws ResourceCreateException, QueryInsertException {
			when(this.productRepository.insert(any())).thenReturn(new ProductEntityBuilder().build(3));
			when(this.accountRepository.fetchOne(any(), eq(AccountEntity.class)))
				.thenReturn(Optional.of(new AccountEntityBuilder().build(5)));

			this.repository.create("::name::", FakeUuid.uuid(5));

			verify(this.productMapper).map(new ProductEntityBuilder().build(3), new AccountEntityBuilder().build(5));
		}

		@Test
		void given_entity_when_product_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			when(this.productRepository.insert(any())).thenReturn(new ProductEntityBuilder().build(2));
			when(this.accountRepository.fetchOne(any(), eq(AccountEntity.class)))
				.thenReturn(Optional.of(new AccountEntityBuilder().build(4)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(7));

			Product product = this.repository.create("::name::", FakeUuid.uuid(4));

			assertEquals(new ProductBuilder().build(7), product);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.productRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(ResourceCreateException.class, () -> this.repository.create("::name::", FakeUuid.uuid(3)));
		}

		@Test
		void given_input_when_account_not_found_then_expect_exception() throws QueryInsertException {
			when(this.productRepository.insert(any())).thenReturn(new ProductEntityBuilder().build(2));
			when(this.accountRepository.fetchOne(any(), eq(AccountEntity.class))).thenReturn(Optional.empty());

			assertThrows(ResourceCreateException.class, () -> this.repository.create("::name::", FakeUuid.uuid(3)));
		}
	}

	@Nested
	class Update {

		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private ProductMapper productMapper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalProductRepository(
				this.productRepository,
				null,
				this.productMapper,
				null
			);
		}

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(1);
			when(this.productRepository.execute(any())).thenReturn(List.of(new TupleBuilder().build(1)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(2));

			this.repository.update(FakeUuid.uuid(6), "::new-name::");

			verify(this.productRepository).update(any(), eq(ProductEntity.class));
		}

		@Test
		void given_input_when_entity_update_fails_then_expect_error() throws QueryExecuteException {
			when(this.productRepository.update(any(), eq(ProductEntity.class))).thenThrow(QueryExecuteException.class);

			assertThrows(ResourceUpdateException.class, () -> this.repository.update(FakeUuid.uuid(9), "::name::"));
		}

		@Test
		void given_input_when_entity_is_not_updated_then_expect_error() throws QueryExecuteException {
			when(this.productRepository.update(any(), eq(ProductEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(2), "::name::")
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(2);
			when(this.productRepository.execute(any())).thenReturn(List.of(new TupleBuilder().build(1)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(5));

			this.repository.update(FakeUuid.uuid(6), "::name::");

			verify(this.productRepository).execute(any());
		}

		@Test
		void given_entity_when_product_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(4);
			when(this.productRepository.execute(any())).thenReturn(List.of(new TupleBuilder().build(1)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(2));

			Product product = this.repository.update(FakeUuid.uuid(8), "::name::");

			assertEquals(new ProductBuilder().build(2), product);
		}

		@Test
		void given_update_when_entity_is_not_available_then_expect_error() throws QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(4);
			when(this.productRepository.execute(any())).thenReturn(List.of());

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(5), "::name::")
			);
		}
	}

	@Nested
	class IsValid {

		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@BeforeEach
		void setUp() {
			this.repository = new LocalProductRepository(
				this.productRepository,
				null,
				null,
				null
			);
		}

		@Test
		void given_input_then_find_how_many_products() {
			this.repository.isValid(FakeUuid.uuid(7));

			verify(this.productRepository).count(any());
		}

		@Test
		void given_input_when_there_is_at_least_one_product_then_return_true() {
			when(this.productRepository.count(any())).thenReturn(1L);

			assertTrue(this.repository.isValid(FakeUuid.uuid(3)));
		}

		@Test
		void given_input_when_there_is_no_products_available_then_return_false() {
			when(this.productRepository.count(any())).thenReturn(0L);

			assertFalse(this.repository.isValid(FakeUuid.uuid(4)));
		}
	}

}

