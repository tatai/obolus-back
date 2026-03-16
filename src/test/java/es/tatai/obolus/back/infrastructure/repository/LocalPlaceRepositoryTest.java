package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.domain.model.PlaceBuilder;
import es.tatai.obolus.back.domain.service.LabelGenerator;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntity;
import es.tatai.obolus.back.infrastructure.entity.PlaceEntityBuilder;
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
class LocalPlaceRepositoryTest {

	@Nested
	class FindAll {
		@InjectMocks
		private LocalPlaceRepository repository;

		@Mock
		private Repository<PlaceEntity> placeRepository;

		@Mock
		private PlaceMapper placeMapper;

		@Test
		void given_input_then_load_places() {
			this.repository.findAll();

			verify(this.placeRepository).execute(any(), eq(PlaceEntity.class));
		}

		@Test
		void given_input_when_entities_are_loaded_then_create_places() {
			when(this.placeRepository.execute(any(), eq(PlaceEntity.class)))
				.thenReturn(Arrays.asList(
					new PlaceEntityBuilder().build(7),
					new PlaceEntityBuilder().build(4)
				));

			this.repository.findAll();

			verify(this.placeMapper).map(new PlaceEntityBuilder().build(7));
			verify(this.placeMapper).map(new PlaceEntityBuilder().build(4));
		}

		@Test
		void given_places_then_return_them() {
			when(this.placeRepository.execute(any(), eq(PlaceEntity.class)))
				.thenReturn(new PlaceEntityBuilder().buildList(3));
			when(this.placeMapper.map(any()))
				.thenReturn(new PlaceBuilder().build(8))
				.thenReturn(new PlaceBuilder().build(5))
				.thenReturn(new PlaceBuilder().build(3));

			List<Place> places = this.repository.findAll();

			assertEquals(
				Arrays.asList(
					new PlaceBuilder().build(8),
					new PlaceBuilder().build(5),
					new PlaceBuilder().build(3)
				),
				places
			);
		}
	}

	@Nested
	class Find {

		@InjectMocks
		private LocalPlaceRepository repository;

		@Mock
		private LocalPlaceRepositoryHelper localPlaceRepositoryHelper;

		@Test
		void given_id_then_find_resource() {
			this.repository.find(FakeUuid.uuid(2));

			verify(this.localPlaceRepositoryHelper).find(FakeUuid.uuid(2));
		}

		@Test
		void given_id_when_resource_is_available_then_return_it() {
			when(this.localPlaceRepositoryHelper.find(any())).thenReturn(Optional.of(new PlaceBuilder().build(7)));

			Optional<Place> place = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.of(new PlaceBuilder().build(7)), place);
		}

		@Test
		void given_id_when_resource_is_not_available_then_return_empty() {
			Optional<Place> place = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.empty(), place);
		}

	}

	@Nested
	class FindByLabel {

		@InjectMocks
		private LocalPlaceRepository repository;

		@Mock
		private Repository<PlaceEntity> placeRepository;

		@Mock
		private PlaceMapper placeMapper;

		@Test
		void given_label_then_load_entity() {
			this.repository.findByLabel("::label::");

			verify(this.placeRepository).fetchOne(any(), eq(PlaceEntity.class));
		}

		@Test
		void given_label_when_entity_is_available_then_create_place() {
			when(this.placeRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new PlaceEntityBuilder().build(4)));

			this.repository.findByLabel("::label::");

			verify(this.placeMapper).map(new PlaceEntityBuilder().build(4));
		}

		@Test
		void given_entity_when_place_is_ready_then_return_it() {
			when(this.placeRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new PlaceEntityBuilder().build(6)));
			when(this.placeMapper.map(any())).thenReturn(new PlaceBuilder().build(2));

			Optional<Place> place = this.repository.findByLabel("::label::");

			assertEquals(Optional.of(new PlaceBuilder().build(2)), place);
		}

		@Test
		void given_label_when_entity_is_not_available_then_return_empty() {
			assertEquals(Optional.empty(), this.repository.findByLabel("::label::"));
		}

	}

	@Nested
	class Create {

		private LocalPlaceRepository repository;

		@Mock
		private Repository<PlaceEntity> placeRepository;

		@Mock
		private PlaceMapper placeMapper;

		@Mock
		private LabelGenerator labelGenerator;

		@BeforeEach
		void setUp() {
			this.repository = new LocalPlaceRepository(
				this.placeRepository,
				null,
				this.placeMapper,
				this.labelGenerator,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC"))
			);
		}

		@Test
		void given_input_then_generate_label() throws ResourceCreateException, QueryInsertException {
			when(this.placeRepository.insert(any())).thenReturn(new PlaceEntityBuilder().build(3));

			this.repository.create("::name::");

			verify(this.labelGenerator).generate("::name::");
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			when(this.labelGenerator.generate(any())).thenReturn("::generated-label::");

			this.repository.create("::name::");

			verify(this.placeRepository).insert(
				new PlaceEntity().setName("::name::")
					.setLabel("::generated-label::")
					.setCreatedAt(FakeClock.dateTime(7))
			);
		}

		@Test
		void given_input_when_entity_is_created_then_create_place() throws ResourceCreateException, QueryInsertException {
			when(this.placeRepository.insert(any())).thenReturn(new PlaceEntityBuilder().build(3));

			this.repository.create("::name::");

			verify(this.placeMapper).map(new PlaceEntityBuilder().build(3));
		}

		@Test
		void given_entity_when_place_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			when(this.placeRepository.insert(any())).thenReturn(new PlaceEntityBuilder().build(2));
			when(this.placeMapper.map(any())).thenReturn(new PlaceBuilder().build(7));

			Place place = this.repository.create("::name::");

			assertEquals(new PlaceBuilder().build(7), place);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.placeRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(ResourceCreateException.class, () -> this.repository.create("::name::"));
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private LocalPlaceRepository repository;

		@Mock
		private Repository<PlaceEntity> placeRepository;

		@Mock
		private LocalPlaceRepositoryHelper repositoryHelper;

		@Mock
		private LabelGenerator labelGenerator;

		@Test
		void given_input_then_generate_label() throws ResourceUpdateException, QueryExecuteException, ResourceNotAvailableException {
			when(this.placeRepository.update(any(), any())).thenReturn(1);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new PlaceBuilder().build(2)));

			this.repository.update(FakeUuid.uuid(6), "::new-name::");

			verify(this.labelGenerator).generate("::new-name::");
		}

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, QueryExecuteException, ResourceNotAvailableException {
			when(this.placeRepository.update(any(), any())).thenReturn(1);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new PlaceBuilder().build(2)));

			this.repository.update(FakeUuid.uuid(6), "::new-name::");

			verify(this.placeRepository).update(any(), eq(PlaceEntity.class));
		}

		@Test
		void given_input_when_entity_update_fails_then_expect_error() throws QueryExecuteException {
			when(this.placeRepository.update(any(), eq(PlaceEntity.class))).thenThrow(QueryExecuteException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.repository.update(FakeUuid.uuid(9), "::name::")
			);
		}

		@Test
		void given_input_when_entity_is_not_updated_then_expect_error() throws QueryExecuteException {
			when(this.placeRepository.update(any(), eq(PlaceEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(2), "::name::")
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.placeRepository.update(any(), any())).thenReturn(2);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new PlaceBuilder().build(5)));

			this.repository.update(FakeUuid.uuid(6), "::name::");

			verify(this.repositoryHelper).find(FakeUuid.uuid(6));
		}

		@Test
		void given_entity_when_place_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.placeRepository.update(any(), any())).thenReturn(4);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new PlaceBuilder().build(2)));

			Place place = this.repository.update(FakeUuid.uuid(8), "::name::");

			assertEquals(new PlaceBuilder().build(2), place);
		}

		@Test
		void given_update_when_entity_is_not_available_then_expect_error() throws QueryExecuteException {
			when(this.placeRepository.update(any(), any())).thenReturn(4);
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
		private LocalPlaceRepository repository;

		@Mock
		private Repository<PlaceEntity> placeRepository;

		@Test
		void given_input_then_find_how_many_places() {
			this.repository.isValid(FakeUuid.uuid(7));

			verify(this.placeRepository).count(any());
		}

		@Test
		void given_input_when_there_is_at_least_one_place_then_return_true() {
			when(this.placeRepository.count(any())).thenReturn(1L);

			assertTrue(this.repository.isValid(FakeUuid.uuid(3)));
		}

		@Test
		void given_input_when_there_is_not_places_available_then_return_false() {
			when(this.placeRepository.count(any())).thenReturn(0L);

			assertFalse(this.repository.isValid(FakeUuid.uuid(4)));
		}
	}

}
