package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantBuilder;
import es.tatai.obolus.back.domain.model.MerchantFilter;
import es.tatai.obolus.back.domain.model.MerchantFilterBuilder;
import es.tatai.obolus.back.domain.service.LabelGenerator;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntityBuilder;
import es.tatai.tools.database_query.Page;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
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
class LocalMerchantRepositoryTest {

	@Nested
	class FindAll {
		@InjectMocks
		private LocalMerchantRepository repository;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Mock
		private MerchantMapper merchantMapper;

		@Test
		void given_input_then_load_merchants() {
			this.repository.findAll();

			verify(this.merchantRepository).execute(any(), eq(MerchantEntity.class));
		}

		@Test
		void given_input_when_entities_are_loaded_then_create_merchants() {
			when(this.merchantRepository.execute(any(), eq(MerchantEntity.class)))
				.thenReturn(Arrays.asList(
					new MerchantEntityBuilder().build(7),
					new MerchantEntityBuilder().build(4)
				));

			this.repository.findAll();

			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(7));
			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(4));
		}

		@Test
		void given_merchants_then_return_them() {
			when(this.merchantRepository.execute(any(), eq(MerchantEntity.class)))
				.thenReturn(new MerchantEntityBuilder().buildList(3));
			when(this.merchantMapper.map(any()))
				.thenReturn(new MerchantBuilder().build(8))
				.thenReturn(new MerchantBuilder().build(5))
				.thenReturn(new MerchantBuilder().build(3));

			List<Merchant> merchants = this.repository.findAll();

			assertEquals(
				Arrays.asList(
					new MerchantBuilder().build(8),
					new MerchantBuilder().build(5),
					new MerchantBuilder().build(3)
				),
				merchants
			);
		}
	}

	@Nested
	class FindAllPaginated {

		@InjectMocks
		private LocalMerchantRepository repository;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Mock
		private MerchantMapper merchantMapper;

		@Test
		void given_input_then_load_merchants() {
			this.repository.findAll(0, 20, new MerchantFilterBuilder().build(4));

			verify(this.merchantRepository).execute(any(), eq(MerchantEntity.class), any(Page.class));
		}

		@Test
		void given_input_when_entities_are_loaded_then_create_merchants() {
			when(this.merchantRepository.execute(any(), eq(MerchantEntity.class), any(Page.class)))
				.thenReturn(Arrays.asList(
					new MerchantEntityBuilder().build(2),
					new MerchantEntityBuilder().build(9),
					new MerchantEntityBuilder().build(5)
				));

			this.repository.findAll(0, 30, new MerchantFilterBuilder().build(7));

			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(2));
			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(9));
			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(5));
		}

		@Test
		void given_merchants_then_return_them() {
			when(this.merchantRepository.execute(any(), eq(MerchantEntity.class), any(Page.class)))
				.thenReturn(new MerchantEntityBuilder().buildList(4));
			when(this.merchantMapper.map(any()))
				.thenReturn(new MerchantBuilder().build(3))
				.thenReturn(new MerchantBuilder().build(6))
				.thenReturn(new MerchantBuilder().build(1))
				.thenReturn(new MerchantBuilder().build(8));

			List<Merchant> merchants = this.repository.findAll(1, 10, new MerchantFilter(Optional.empty()));

			assertEquals(
				Arrays.asList(
					new MerchantBuilder().build(3),
					new MerchantBuilder().build(6),
					new MerchantBuilder().build(1),
					new MerchantBuilder().build(8)
				),
				merchants
			);
		}
	}

	@Nested
	class Count {

		@InjectMocks
		private LocalMerchantRepository repository;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Test
		void given_filter_then_count_merchants() {
			this.repository.count(new MerchantFilterBuilder().build(3));

			verify(this.merchantRepository).count(any());
		}

		@Test
		void given_filter_then_return_count() {
			when(this.merchantRepository.count(any())).thenReturn(17L);

			long count = this.repository.count(new MerchantFilterBuilder().build(8));

			assertEquals(17L, count);
		}
	}

	@Nested
	class Find {

		@InjectMocks
		private LocalMerchantRepository repository;

		@Mock
		private LocalMerchantRepositoryHelper localMerchantRepositoryHelper;

		@Test
		void given_id_then_find_resource() {
			this.repository.find(FakeUuid.uuid(2));

			verify(this.localMerchantRepositoryHelper).find(FakeUuid.uuid(2));
		}

		@Test
		void given_id_when_resource_is_available_then_return_it() {
			when(this.localMerchantRepositoryHelper.find(any())).thenReturn(Optional.of(new MerchantBuilder().build(7)));

			Optional<Merchant> merchant = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.of(new MerchantBuilder().build(7)), merchant);
		}

		@Test
		void given_id_when_resource_is_not_available_then_return_empty() {
			Optional<Merchant> merchant = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.empty(), merchant);
		}

	}

	@Nested
	class FindByLabel {

		@InjectMocks
		private LocalMerchantRepository repository;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Mock
		private MerchantMapper merchantMapper;

		@Test
		void given_label_then_load_entity() {
			this.repository.findByLabel("::label::");

			verify(this.merchantRepository).fetchOne(any(), eq(MerchantEntity.class));
		}

		@Test
		void given_label_when_entity_is_available_then_create_merchant() {
			when(this.merchantRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new MerchantEntityBuilder().build(4)));

			this.repository.findByLabel("::label::");

			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(4));
		}

		@Test
		void given_entity_when_merchant_is_ready_then_return_it() {
			when(this.merchantRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new MerchantEntityBuilder().build(6)));
			when(this.merchantMapper.map(any())).thenReturn(new MerchantBuilder().build(2));

			Optional<Merchant> merchant = this.repository.findByLabel("::label::");

			assertEquals(Optional.of(new MerchantBuilder().build(2)), merchant);
		}

		@Test
		void given_label_when_entity_is_not_available_then_return_empty() {
			assertEquals(Optional.empty(), this.repository.findByLabel("::label::"));
		}

	}

	@Nested
	class Create {

		private LocalMerchantRepository repository;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Mock
		private MerchantMapper merchantMapper;

		@Mock
		private LabelGenerator labelGenerator;

		@BeforeEach
		void setUp() {
			this.repository = new LocalMerchantRepository(
				this.merchantRepository,
				null,
				this.merchantMapper,
				this.labelGenerator,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC"))
			);
		}

		@Test
		void given_input_then_generate_label() throws ResourceCreateException, QueryInsertException {
			when(this.merchantRepository.insert(any())).thenReturn(new MerchantEntityBuilder().build(3));

			this.repository.create("::name::");

			verify(this.labelGenerator).generate("::name::");
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			when(this.labelGenerator.generate(any())).thenReturn("::generated-label::");

			this.repository.create("::name::");

			verify(this.merchantRepository).insert(
				new MerchantEntity().setName("::name::")
					.setLabel("::generated-label::")
					.setCreatedAt(FakeClock.dateTime(7))
			);
		}

		@Test
		void given_input_when_entity_is_created_then_create_merchant() throws ResourceCreateException, QueryInsertException {
			when(this.merchantRepository.insert(any())).thenReturn(new MerchantEntityBuilder().build(3));

			this.repository.create("::name::");

			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(3));
		}

		@Test
		void given_entity_when_merchant_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			when(this.merchantRepository.insert(any())).thenReturn(new MerchantEntityBuilder().build(2));
			when(this.merchantMapper.map(any())).thenReturn(new MerchantBuilder().build(7));

			Merchant merchant = this.repository.create("::name::");

			assertEquals(new MerchantBuilder().build(7), merchant);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.merchantRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(ResourceCreateException.class, () -> this.repository.create("::name::"));
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private LocalMerchantRepository repository;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Mock
		private LocalMerchantRepositoryHelper repositoryHelper;

		@Mock
		private LabelGenerator labelGenerator;

		@Test
		void given_input_then_generate_label() throws ResourceUpdateException, QueryExecuteException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any())).thenReturn(1);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new MerchantBuilder().build(2)));

			this.repository.update(FakeUuid.uuid(6), "::new-name::");

			verify(this.labelGenerator).generate("::new-name::");
		}

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, QueryExecuteException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any())).thenReturn(1);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new MerchantBuilder().build(2)));

			this.repository.update(FakeUuid.uuid(6), "::new-name::");

			verify(this.merchantRepository).update(any(), eq(MerchantEntity.class));
		}

		@Test
		void given_input_when_entity_update_fails_then_expect_error() throws QueryExecuteException {
			when(this.merchantRepository.update(
				any(),
				eq(MerchantEntity.class)
			)).thenThrow(QueryExecuteException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.repository.update(FakeUuid.uuid(9), "::name::")
			);
		}

		@Test
		void given_input_when_entity_is_not_updated_then_expect_error() throws QueryExecuteException {
			when(this.merchantRepository.update(any(), eq(MerchantEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(2), "::name::")
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.merchantRepository.update(any(), any())).thenReturn(2);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new MerchantBuilder().build(5)));

			this.repository.update(FakeUuid.uuid(6), "::name::");

			verify(this.repositoryHelper).find(FakeUuid.uuid(6));
		}

		@Test
		void given_entity_when_merchant_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.merchantRepository.update(any(), any())).thenReturn(4);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new MerchantBuilder().build(2)));

			Merchant merchant = this.repository.update(FakeUuid.uuid(8), "::name::");

			assertEquals(new MerchantBuilder().build(2), merchant);
		}

		@Test
		void given_update_when_entity_is_not_available_then_expect_error() throws QueryExecuteException {
			when(this.merchantRepository.update(any(), any())).thenReturn(4);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.empty());

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(5), "::name::")
			);
		}
	}

	@Nested
	class IsValid {

		@InjectMocks
		private LocalMerchantRepository repository;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Test
		void given_input_then_find_how_many_merchants() {
			this.repository.isValid(FakeUuid.uuid(7));

			verify(this.merchantRepository).count(any());
		}

		@Test
		void given_input_when_there_is_at_least_one_merchant_then_return_true() {
			when(this.merchantRepository.count(any())).thenReturn(1L);

			assertTrue(this.repository.isValid(FakeUuid.uuid(3)));
		}

		@Test
		void given_input_when_there_is_not_merchants_available_then_return_false() {
			when(this.merchantRepository.count(any())).thenReturn(0L);

			assertFalse(this.repository.isValid(FakeUuid.uuid(4)));
		}
	}

}
