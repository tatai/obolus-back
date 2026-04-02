package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.TestTuple;
import es.tatai.obolus.back.TupleBuilder;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Product;
import es.tatai.obolus.back.domain.model.ProductBuilder;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.util.HydrationException;
import es.tatai.obolus.back.domain.util.JsonHydrator;
import es.tatai.obolus.back.infrastructure.entity.AccountEntity;
import es.tatai.obolus.back.infrastructure.entity.AccountEntityBuilder;
import es.tatai.obolus.back.infrastructure.entity.ProductEntity;
import es.tatai.obolus.back.infrastructure.entity.ProductEntityBuilder;
import es.tatai.obolus.back.infrastructure.entity.ProjectFileConfigurationEntity;
import es.tatai.obolus.back.infrastructure.entity.ProjectFileConfigurationEntityBuilder;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import org.hibernate.jpa.spi.NativeQueryTupleTransformer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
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

		@InjectMocks
		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private ProductMapper productMapper;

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

		@InjectMocks
		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private ProductMapper productMapper;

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
	class Configuration {

		@InjectMocks
		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private JsonHydrator jsonHydrator;

		@Test
		void given_id_then_load_configuration() {
			this.repository.configuration(FakeUuid.uuid(8));

			verify(this.productRepository).fetchOne(any());
		}

		@Test
		void given_id_when_configuration_is_available_then_hydrate_it() throws HydrationException {
			when(this.productRepository.fetchOne(any()))
				.thenReturn(
					Optional.of(new NativeQueryTupleTransformer()
						.transformTuple(
							Arrays.asList(FakeUuid.uuid(6), "::file-type::", "::file-configuration::").toArray(),
							Arrays.asList("id", "fileType", "fileConfiguration").toArray(new String[0])
						)
					)
				);
			when(this.jsonHydrator.hydrate(any(), eq(ProjectFileConfigurationEntity.class)))
				.thenReturn(new ProjectFileConfigurationEntityBuilder().build(2));

			this.repository.configuration(FakeUuid.uuid(5));

			verify(this.jsonHydrator).hydrate("::file-configuration::", ProjectFileConfigurationEntity.class);
		}

		@Test
		void given_id_when_configuration_is_available_then_return_it() throws HydrationException {
			when(this.productRepository.fetchOne(any()))
				.thenReturn(
					Optional.of(new NativeQueryTupleTransformer()
						.transformTuple(
							Arrays.asList(FakeUuid.uuid(1), "::file-type::", "::file-configuration::").toArray(),
							Arrays.asList("id", "fileType", "fileConfiguration").toArray(new String[0])
						)
					)
				);
			when(this.jsonHydrator.hydrate(any(), eq(ProjectFileConfigurationEntity.class)))
				.thenReturn(new ProjectFileConfigurationEntity(2, 3, 4, 7, 'w', null));

			Optional<ProductConfiguration> configuration = this.repository.configuration(FakeUuid.uuid(7));

			assertEquals(
				Optional.of(new ProductConfiguration(
					FakeUuid.uuid(1),
					"::file-type::",
					new ProjectFileConfiguration(2, 3, 4, 7, 'w', Optional.empty())
				)),
				configuration
			);
		}

		@Test
		void given_id_when_configuration_is_not_available_then_return_empty() {
			when(this.productRepository.fetchOne(any())).thenReturn(Optional.empty());

			Optional<ProductConfiguration> configuration = this.repository.configuration(FakeUuid.uuid(4));

			assertEquals(Optional.empty(), configuration);
		}

		@Test
		void given_configuration_when_it_is_not_valid_then_expect_empty() throws HydrationException {
			when(this.productRepository.fetchOne(any()))
				.thenReturn(
					Optional.of(new NativeQueryTupleTransformer()
						.transformTuple(
							Arrays.asList(FakeUuid.uuid(2), "::file-type::", "::file-configuration::").toArray(),
							Arrays.asList("id", "fileType", "fileConfiguration").toArray(new String[0])
						)
					)
				);
			when(this.jsonHydrator.hydrate(any(), eq(ProjectFileConfigurationEntity.class)))
				.thenThrow(HydrationException.class);

			Optional<ProductConfiguration> configuration = this.repository.configuration(FakeUuid.uuid(7));

			assertEquals(Optional.empty(), configuration);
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
				null,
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

		@InjectMocks
		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private ProductMapper productMapper;

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(1);
			when(this.productRepository.execute(any())).thenReturn(List.of(new TupleBuilder().build(1)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(2));

			this.repository.update(FakeUuid.uuid(6), "::new-name::", FakeUuid.uuid(4));

			verify(this.productRepository).update(any(), eq(ProductEntity.class));
		}

		@Test
		void given_input_when_entity_update_fails_then_expect_error() throws QueryExecuteException {
			when(this.productRepository.update(any(), eq(ProductEntity.class))).thenThrow(QueryExecuteException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.repository.update(FakeUuid.uuid(9), "::name::", FakeUuid.uuid(2))
			);
		}

		@Test
		void given_input_when_entity_is_not_updated_then_expect_error() throws QueryExecuteException {
			when(this.productRepository.update(any(), eq(ProductEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(2), "::name::", FakeUuid.uuid(8))
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(2);
			when(this.productRepository.execute(any())).thenReturn(List.of(new TupleBuilder().build(1)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(5));

			this.repository.update(FakeUuid.uuid(6), "::name::", FakeUuid.uuid(3));

			verify(this.productRepository).execute(any());
		}

		@Test
		void given_entity_when_product_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(4);
			when(this.productRepository.execute(any())).thenReturn(List.of(new TupleBuilder().build(1)));
			when(this.productMapper.map(any(), any())).thenReturn(new ProductBuilder().build(2));

			Product product = this.repository.update(FakeUuid.uuid(8), "::name::", FakeUuid.uuid(7));

			assertEquals(new ProductBuilder().build(2), product);
		}

		@Test
		void given_update_when_entity_is_not_available_then_expect_error() throws QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(4);
			when(this.productRepository.execute(any())).thenReturn(List.of());

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(5), "::name::", FakeUuid.uuid(1))
			);
		}
	}

	@Nested
	class UpdateConfiguration {

		@InjectMocks
		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

		@Mock
		private JsonHydrator jsonHydrator;

		@Test
		void given_input_then_dehydrate_file_configuration() throws ResourceUpdateException, ResourceNotAvailableException, HydrationException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(1);
			when(this.productRepository.fetchOne(any()))
				.thenReturn(
					Optional.of(new NativeQueryTupleTransformer()
						.transformTuple(
							Arrays.asList(FakeUuid.uuid(3), "::file-type::", "::file-configuration::").toArray(),
							Arrays.asList("id", "fileType", "fileConfiguration").toArray(new String[0])
						)
					)
				);
			when(this.jsonHydrator.dehydrate(any())).thenReturn("::json::");
			when(this.jsonHydrator.hydrate(any(), eq(ProjectFileConfigurationEntity.class)))
				.thenReturn(new ProjectFileConfigurationEntityBuilder().build(5));

			this.repository.updateConfiguration(
				FakeUuid.uuid(4),
				"csv",
				new ProjectFileConfiguration(1, 2, 3, 4, 'S', Optional.empty())
			);

			verify(this.jsonHydrator).dehydrate(
				new ProjectFileConfigurationEntity(1, 2, 3, 4, 'S', null)
			);
		}

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, ResourceNotAvailableException, HydrationException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(1);
			when(this.productRepository.fetchOne(any()))
				.thenReturn(
					Optional.of(new NativeQueryTupleTransformer()
						.transformTuple(
							Arrays.asList(FakeUuid.uuid(6), "::file-type::", "::file-configuration::").toArray(),
							Arrays.asList("id", "fileType", "fileConfiguration").toArray(new String[0])
						)
					)
				);
			when(this.jsonHydrator.dehydrate(any())).thenReturn("::json::");
			when(this.jsonHydrator.hydrate(any(), eq(ProjectFileConfigurationEntity.class)))
				.thenReturn(new ProjectFileConfigurationEntityBuilder().build(3));

			this.repository.updateConfiguration(
				FakeUuid.uuid(9),
				"xlsx",
				new ProjectFileConfiguration(5, 6, 7, 8, 'T', Optional.empty())
			);

			verify(this.productRepository).update(any(), eq(ProductEntity.class));
		}

		@Test
		void given_input_when_dehydration_fails_then_expect_error() throws HydrationException {
			when(this.jsonHydrator.dehydrate(any())).thenThrow(HydrationException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.repository.updateConfiguration(
					FakeUuid.uuid(2),
					"csv",
					new ProjectFileConfiguration(0, 1, 2, 3, 'A', Optional.empty())
				)
			);
		}

		@Test
		void given_input_when_no_rows_are_updated_then_expect_error() throws HydrationException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(0);
			when(this.jsonHydrator.dehydrate(any())).thenReturn("::json::");

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.updateConfiguration(
					FakeUuid.uuid(7),
					"xlsx",
					new ProjectFileConfiguration(1, 2, 3, 4, 'B', Optional.empty())
				)
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_configuration() throws ResourceUpdateException, ResourceNotAvailableException, HydrationException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(3);
			when(this.productRepository.fetchOne(any()))
				.thenReturn(
					Optional.of(new NativeQueryTupleTransformer()
						.transformTuple(
							Arrays.asList(FakeUuid.uuid(5), "::file-type::", "::file-configuration::").toArray(),
							Arrays.asList("id", "fileType", "fileConfiguration").toArray(new String[0])
						)
					)
				);
			when(this.jsonHydrator.dehydrate(any())).thenReturn("::json::");
			when(this.jsonHydrator.hydrate(any(), eq(ProjectFileConfigurationEntity.class)))
				.thenReturn(new ProjectFileConfigurationEntityBuilder().build(4));

			this.repository.updateConfiguration(
				FakeUuid.uuid(8),
				"csv",
				new ProjectFileConfiguration(2, 3, 4, 5, 'C', Optional.empty())
			);

			verify(this.productRepository).fetchOne(any());
		}

		@Test
		void given_input_when_configuration_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, HydrationException, QueryExecuteException {
			when(this.productRepository.update(any(), any())).thenReturn(2);
			when(this.productRepository.fetchOne(any()))
				.thenReturn(
					Optional.of(new NativeQueryTupleTransformer()
						.transformTuple(
							Arrays.asList(FakeUuid.uuid(3), "xlsx", "::file-configuration::").toArray(),
							Arrays.asList("id", "fileType", "fileConfiguration").toArray(new String[0])
						)
					)
				);
			when(this.jsonHydrator.dehydrate(any())).thenReturn("::json::");
			when(this.jsonHydrator.hydrate(any(), eq(ProjectFileConfigurationEntity.class)))
				.thenReturn(new ProjectFileConfigurationEntity(5, 6, 7, 8, 'D', null));

			ProductConfiguration configuration = this.repository.updateConfiguration(
				FakeUuid.uuid(1),
				"xlsx",
				new ProjectFileConfiguration(5, 6, 7, 8, 'D', Optional.empty())
			);

			assertEquals(
				new ProductConfiguration(
					FakeUuid.uuid(3),
					"xlsx",
					new ProjectFileConfiguration(5, 6, 7, 8, 'D', Optional.empty())
				),
				configuration
			);
		}

	}

	@Nested
	class IsValid {

		@InjectMocks
		private LocalProductRepository repository;

		@Mock
		private Repository<ProductEntity> productRepository;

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

