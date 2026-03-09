package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.CategoryGroup;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.accounting.back.infrastructure.entity.CategoryGroupEntityBuilder;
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
class LocalCategoryGroupRepositoryTest {

	@Nested
	class FindAll {
		@InjectMocks
		private LocalCategoryGroupRepository repository;

		@Mock
		private Repository<CategoryGroupEntity> categoryGroupRepository;

		@Mock
		private CategoryGroupMapper categoryGroupMapper;

		@Test
		void given_input_then_load_category_groups() {
			this.repository.findAll();

			verify(this.categoryGroupRepository).execute(any(), eq(CategoryGroupEntity.class));
		}

		@Test
		void given_input_when_entities_are_loaded_then_create_category_groups() {
			when(this.categoryGroupRepository.execute(any(), eq(CategoryGroupEntity.class)))
				.thenReturn(Arrays.asList(
					new CategoryGroupEntityBuilder().build(7),
					new CategoryGroupEntityBuilder().build(4)
				));

			this.repository.findAll();

			verify(this.categoryGroupMapper).map(new CategoryGroupEntityBuilder().build(7));
			verify(this.categoryGroupMapper).map(new CategoryGroupEntityBuilder().build(4));
		}

		@Test
		void given_category_groups_then_return_them() {
			when(this.categoryGroupRepository.execute(any(), eq(CategoryGroupEntity.class)))
				.thenReturn(new CategoryGroupEntityBuilder().buildList(3));
			when(this.categoryGroupMapper.map(any()))
				.thenReturn(new CategoryGroupBuilder().build(8))
				.thenReturn(new CategoryGroupBuilder().build(5))
				.thenReturn(new CategoryGroupBuilder().build(3));

			List<CategoryGroup> categoryGroups = this.repository.findAll();

			assertEquals(
				Arrays.asList(
					new CategoryGroupBuilder().build(8),
					new CategoryGroupBuilder().build(5),
					new CategoryGroupBuilder().build(3)
				),
				categoryGroups
			);
		}
	}

	@Nested
	class Find {

		@InjectMocks
		private LocalCategoryGroupRepository repository;

		@Mock
		private LocalCategoryGroupRepositoryHelper localCategoryGroupRepositoryHelper;

		@Test
		void given_id_then_find_resource() {
			this.repository.find(FakeUuid.uuid(2));

			verify(this.localCategoryGroupRepositoryHelper).find(FakeUuid.uuid(2));
		}

		@Test
		void given_id_when_resource_is_available_then_return_it() {
			when(this.localCategoryGroupRepositoryHelper.find(any())).thenReturn(Optional.of(new CategoryGroupBuilder().build(
				7)));

			Optional<CategoryGroup> categoryGroup = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.of(new CategoryGroupBuilder().build(7)), categoryGroup);
		}

		@Test
		void given_id_when_resource_is_not_available_then_return_empty() {
			Optional<CategoryGroup> categoryGroup = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.empty(), categoryGroup);
		}

	}

	@Nested
	class Create {

		private LocalCategoryGroupRepository repository;

		@Mock
		private Repository<CategoryGroupEntity> categoryGroupRepository;

		@Mock
		private CategoryGroupMapper categoryGroupMapper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalCategoryGroupRepository(
				this.categoryGroupRepository,
				null,
				this.categoryGroupMapper,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC"))
			);
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			this.repository.create("::name::");

			verify(this.categoryGroupRepository).insert(
				new CategoryGroupEntity().setName("::name::").setCreatedAt(FakeClock.dateTime(7))
			);
		}

		@Test
		void given_input_when_entity_is_created_then_create_category_group() throws ResourceCreateException, QueryInsertException {
			when(this.categoryGroupRepository.insert(any())).thenReturn(new CategoryGroupEntityBuilder().build(3));

			this.repository.create("::name::");

			verify(this.categoryGroupMapper).map(new CategoryGroupEntityBuilder().build(3));
		}

		@Test
		void given_entity_when_category_group_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			when(this.categoryGroupRepository.insert(any())).thenReturn(new CategoryGroupEntityBuilder().build(2));
			when(this.categoryGroupMapper.map(any())).thenReturn(new CategoryGroupBuilder().build(7));

			CategoryGroup categoryGroup = this.repository.create("::name::");

			assertEquals(new CategoryGroupBuilder().build(7), categoryGroup);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.categoryGroupRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(ResourceCreateException.class, () -> this.repository.create("::name::"));
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private LocalCategoryGroupRepository repository;

		@Mock
		private Repository<CategoryGroupEntity> categoryGroupRepository;

		@Mock
		private LocalCategoryGroupRepositoryHelper repositoryHelper;

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, QueryExecuteException, ResourceNotAvailableException {
			when(this.categoryGroupRepository.update(any(), any())).thenReturn(1);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new CategoryGroupBuilder().build(2)));

			this.repository.update(FakeUuid.uuid(6), "::new-name::");

			verify(this.categoryGroupRepository).update(any(), eq(CategoryGroupEntity.class));
		}

		@Test
		void given_input_when_entity_update_fails_then_expect_error() throws QueryExecuteException {
			when(this.categoryGroupRepository.update(any(), eq(CategoryGroupEntity.class))).thenThrow(
				QueryExecuteException.class);

			assertThrows(ResourceUpdateException.class, () -> this.repository.update(FakeUuid.uuid(9), "::name::"));
		}

		@Test
		void given_input_when_entity_is_not_updated_then_expect_error() throws QueryExecuteException {
			when(this.categoryGroupRepository.update(any(), eq(CategoryGroupEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(2), "::name::")
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.categoryGroupRepository.update(any(), any())).thenReturn(2);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new CategoryGroupBuilder().build(5)));

			this.repository.update(FakeUuid.uuid(6), "::name::");

			verify(this.repositoryHelper).find(FakeUuid.uuid(6));
		}

		@Test
		void given_entity_when_category_group_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.categoryGroupRepository.update(any(), any())).thenReturn(4);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new CategoryGroupBuilder().build(2)));

			CategoryGroup categoryGroup = this.repository.update(FakeUuid.uuid(8), "::name::");

			assertEquals(new CategoryGroupBuilder().build(2), categoryGroup);
		}

		@Test
		void given_update_when_entity_is_not_available_then_expect_error() throws QueryExecuteException {
			when(this.categoryGroupRepository.update(any(), any())).thenReturn(4);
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
		private LocalCategoryGroupRepository repository;

		@Mock
		private Repository<CategoryGroupEntity> categoryGroupRepository;

		@Test
		void given_input_then_find_how_many_category_groups() {
			this.repository.isValid(FakeUuid.uuid(7));

			verify(this.categoryGroupRepository).count(any());
		}

		@Test
		void given_input_when_there_is_at_least_one_category_group_then_return_true() {
			when(this.categoryGroupRepository.count(any())).thenReturn(1L);

			assertTrue(this.repository.isValid(FakeUuid.uuid(3)));
		}

		@Test
		void given_input_when_there_is_not_category_groups_available_then_return_false() {
			when(this.categoryGroupRepository.count(any())).thenReturn(0L);

			assertFalse(this.repository.isValid(FakeUuid.uuid(4)));
		}
	}

}

