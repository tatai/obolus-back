package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.TestTuple;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryBuilder;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import es.tatai.obolus.back.domain.model.CategoryUpdateInput;
import es.tatai.obolus.back.domain.service.LabelGenerator;
import es.tatai.obolus.back.infrastructure.entity.CategoryEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryEntityBuilder;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntity;
import es.tatai.obolus.back.infrastructure.entity.CategoryGroupEntityBuilder;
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
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalCategoryRepositoryTest {

	@Nested
	class FindAll {

		@InjectMocks
		private LocalCategoryRepository repository;

		@Mock
		private Repository<CategoryEntity> categoryRepository;

		@Mock
		private CategoryMapper categoryMapper;

		@Test
		void given_input_then_load_categories() {
			this.repository.findAll();

			verify(this.categoryRepository).execute(any());
		}

		@Test
		void given_input_when_tuples_are_loaded_then_create_categories() {
			CategoryEntity entity7 = new CategoryEntityBuilder().build(7);
			CategoryGroupEntity group1 = new CategoryGroupEntityBuilder().build(1);
			CategoryEntity entity4 = new CategoryEntityBuilder().build(4);
			CategoryGroupEntity group2 = new CategoryGroupEntityBuilder().build(2);
			when(this.categoryRepository.execute(any()))
				.thenReturn(Arrays.asList(
					new TestTuple(Arrays.asList(entity7, group1)),
					new TestTuple(Arrays.asList(entity4, group2))
				));

			this.repository.findAll();

			verify(this.categoryMapper).map(entity7, group1);
			verify(this.categoryMapper).map(entity4, group2);
		}

		@Test
		void given_categories_then_return_them() {
			Category category8 = new CategoryBuilder().build(8);
			Category category5 = new CategoryBuilder().build(5);
			when(this.categoryRepository.execute(any()))
				.thenReturn(Arrays.asList(
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(7),
						new CategoryGroupEntityBuilder().build(1)
					)),
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(4),
						new CategoryGroupEntityBuilder().build(2)
					))
				));
			when(this.categoryMapper.map(any(CategoryEntity.class), any(CategoryGroupEntity.class)))
				.thenReturn(category8)
				.thenReturn(category5);

			List<Category> categories = this.repository.findAll();

			assertEquals(Arrays.asList(category8, category5), categories);
		}
	}

	@Nested
	class FindAllByCategoryGroupId {

		@InjectMocks
		private LocalCategoryRepository repository;

		@Mock
		private Repository<CategoryEntity> categoryRepository;

		@Mock
		private CategoryMapper categoryMapper;

		@Test
		void given_category_group_id_then_load_categories() {
			this.repository.findAllByCategoryGroupId(FakeUuid.uuid(5));

			verify(this.categoryRepository).execute(any());
		}

		@Test
		void given_category_group_id_when_tuples_are_loaded_then_create_categories() {
			CategoryEntity entity7 = new CategoryEntityBuilder().build(7);
			CategoryGroupEntity group1 = new CategoryGroupEntityBuilder().build(1);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(new TestTuple(Arrays.asList(entity7, group1))));

			this.repository.findAllByCategoryGroupId(FakeUuid.uuid(5));

			verify(this.categoryMapper).map(entity7, group1);
		}

		@Test
		void given_category_group_id_when_categories_are_ready_then_return_them() {
			Category category8 = new CategoryBuilder().build(8);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(7),
						new CategoryGroupEntityBuilder().build(1)
					))
				));
			when(this.categoryMapper.map(any(CategoryEntity.class), any(CategoryGroupEntity.class))).thenReturn(
				category8);

			List<Category> categories = this.repository.findAllByCategoryGroupId(FakeUuid.uuid(5));

			assertEquals(Collections.singletonList(category8), categories);
		}
	}

	@Nested
	class Find {

		@InjectMocks
		private LocalCategoryRepository repository;

		@Mock
		private Repository<CategoryEntity> categoryRepository;

		@Mock
		private CategoryMapper categoryMapper;

		@Test
		void given_id_then_load_category() {
			this.repository.find(FakeUuid.uuid(2));

			verify(this.categoryRepository).execute(any());
		}

		@Test
		void given_id_when_tuple_is_loaded_then_create_category() {
			CategoryEntity entity7 = new CategoryEntityBuilder().build(7);
			CategoryGroupEntity group1 = new CategoryGroupEntityBuilder().build(1);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(new TestTuple(Arrays.asList(entity7, group1))));
			when(this.categoryMapper.map(
				any(CategoryEntity.class),
				any(CategoryGroupEntity.class)
			)).thenReturn(new CategoryBuilder().build(8));

			this.repository.find(FakeUuid.uuid(2));

			verify(this.categoryMapper).map(entity7, group1);
		}

		@Test
		void given_id_when_category_is_available_then_return_it() {
			Category category8 = new CategoryBuilder().build(8);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(7),
						new CategoryGroupEntityBuilder().build(1)
					))
				));
			when(this.categoryMapper.map(any(CategoryEntity.class), any(CategoryGroupEntity.class))).thenReturn(
				category8);

			Optional<Category> category = this.repository.find(FakeUuid.uuid(2));

			assertEquals(Optional.of(category8), category);
		}

		@Test
		void given_id_when_category_is_not_available_then_return_empty() {
			Optional<Category> category = this.repository.find(FakeUuid.uuid(2));

			assertEquals(Optional.empty(), category);
		}
	}

	@Nested
	class FindByLabel {

		@InjectMocks
		private LocalCategoryRepository repository;

		@Mock
		private Repository<CategoryEntity> categoryRepository;

		@Mock
		private CategoryMapper categoryMapper;

		@Test
		void given_label_then_load_category() {
			this.repository.findByLabel("::label::");

			verify(this.categoryRepository).execute(any());
		}

		@Test
		void given_label_when_tuple_is_loaded_then_create_category() {
			CategoryEntity entity3 = new CategoryEntityBuilder().build(3);
			CategoryGroupEntity group6 = new CategoryGroupEntityBuilder().build(6);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(new TestTuple(Arrays.asList(entity3, group6))));
			when(this.categoryMapper.map(
				any(CategoryEntity.class),
				any(CategoryGroupEntity.class)
			)).thenReturn(new CategoryBuilder().build(9));

			this.repository.findByLabel("::label::");

			verify(this.categoryMapper).map(entity3, group6);
		}

		@Test
		void given_label_when_category_is_available_then_return_it() {
			Category category9 = new CategoryBuilder().build(9);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(3),
						new CategoryGroupEntityBuilder().build(6)
					))
				));
			when(this.categoryMapper.map(any(CategoryEntity.class), any(CategoryGroupEntity.class))).thenReturn(
				category9);

			Optional<Category> category = this.repository.findByLabel("::label::");

			assertEquals(Optional.of(category9), category);
		}

		@Test
		void given_label_when_category_is_not_available_then_return_empty() {
			Optional<Category> category = this.repository.findByLabel("::label::");

			assertEquals(Optional.empty(), category);
		}

	}

	@Nested
	class Create {

		private LocalCategoryRepository repository;

		@Mock
		private Repository<CategoryEntity> categoryRepository;

		@Mock
		private CategoryMapper categoryMapper;

		@Mock
		private LabelGenerator labelGenerator;

		@BeforeEach
		void setUp() {
			this.repository = new LocalCategoryRepository(
				this.categoryRepository,
				this.categoryMapper,
				this.labelGenerator,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC"))
			);
		}

		@Test
		void given_input_then_generate_label_from_category_group_name_and_name() throws ResourceCreateException, QueryInsertException {
			when(this.categoryRepository.insert(any())).thenReturn(new CategoryEntityBuilder().build(3));

			this.repository.create(
				"::name::",
				new CategoryGroup(FakeUuid.uuid(5), "::group-name::", FakeClock.dateTime(5))
			);

			verify(this.labelGenerator).generate("::group-name::");
			verify(this.labelGenerator).generate("::name::");
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			when(this.labelGenerator.generate(any())).thenReturn("::generated-label::");
			when(this.categoryRepository.insert(any())).thenReturn(new CategoryEntityBuilder().build(3));

			this.repository.create("::name::", new CategoryGroupBuilder().build(5));

			verify(this.categoryRepository).insert(
				new CategoryEntity()
					.setName("::name::")
					.setLabel("::generated-label::-::generated-label::")
					.setCategoryGroupId(FakeUuid.uuid(5))
					.setExpense(true)
					.setCreatedAt(FakeClock.dateTime(7))
			);
		}

		@Test
		void given_input_when_entities_are_ready_then_create_category() throws ResourceCreateException, QueryInsertException {
			CategoryEntity insertedEntity = new CategoryEntityBuilder().build(3);
			CategoryGroup categoryGroup = new CategoryGroupBuilder().build(5);
			when(this.categoryRepository.insert(any())).thenReturn(insertedEntity);

			this.repository.create("::name::", categoryGroup);

			verify(this.categoryMapper).map(insertedEntity, categoryGroup);
		}

		@Test
		void given_entity_when_category_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			Category expectedCategory = new CategoryBuilder().build(7);
			when(this.categoryRepository.insert(any())).thenReturn(new CategoryEntityBuilder().build(3));
			when(this.categoryMapper.map(any(CategoryEntity.class), any(CategoryGroup.class))).thenReturn(
				expectedCategory);

			Category category = this.repository.create("::name::", new CategoryGroupBuilder().build(5));

			assertEquals(expectedCategory, category);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.categoryRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.repository.create("::name::", new CategoryGroupBuilder().build(2))
			);
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private LocalCategoryRepository repository;

		@Mock
		private Repository<CategoryEntity> categoryRepository;

		@Mock
		private CategoryMapper categoryMapper;

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, QueryExecuteException, ResourceNotAvailableException {
			when(this.categoryRepository.update(any(), any())).thenReturn(1);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(7),
						new CategoryGroupEntityBuilder().build(1)
					))
				));
			when(this.categoryMapper.map(
				any(CategoryEntity.class),
				any(CategoryGroupEntity.class)
			)).thenReturn(new CategoryBuilder().build(2));

			this.repository.update(FakeUuid.uuid(6), new CategoryUpdateInput("::new-name::", FakeUuid.uuid(3), false));

			verify(this.categoryRepository).update(any(), eq(CategoryEntity.class));
		}

		@Test
		void given_input_when_entity_update_fails_then_expect_error() throws QueryExecuteException {
			when(this.categoryRepository.update(
				any(),
				eq(CategoryEntity.class)
			)).thenThrow(QueryExecuteException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.repository.update(
					FakeUuid.uuid(9),
					new CategoryUpdateInput("::name::", FakeUuid.uuid(4), true)
				)
			);
		}

		@Test
		void given_input_when_entity_is_not_updated_then_expect_error() throws QueryExecuteException {
			when(this.categoryRepository.update(any(), eq(CategoryEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(
					FakeUuid.uuid(2),
					new CategoryUpdateInput("::name::", FakeUuid.uuid(8), true)
				)
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.categoryRepository.update(any(), any())).thenReturn(2);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(7),
						new CategoryGroupEntityBuilder().build(1)
					))
				));
			when(this.categoryMapper.map(
				any(CategoryEntity.class),
				any(CategoryGroupEntity.class)
			)).thenReturn(new CategoryBuilder().build(5));

			this.repository.update(FakeUuid.uuid(6), new CategoryUpdateInput("::name::", FakeUuid.uuid(1), false));

			verify(this.categoryRepository).execute(any());
		}

		@Test
		void given_entity_when_category_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			Category expectedCategory = new CategoryBuilder().build(2);
			when(this.categoryRepository.update(any(), any())).thenReturn(4);
			when(this.categoryRepository.execute(any()))
				.thenReturn(List.of(
					new TestTuple(Arrays.asList(
						new CategoryEntityBuilder().build(7),
						new CategoryGroupEntityBuilder().build(1)
					))
				));
			when(this.categoryMapper.map(any(CategoryEntity.class), any(CategoryGroupEntity.class))).thenReturn(
				expectedCategory);

			Category category = this.repository.update(
				FakeUuid.uuid(8),
				new CategoryUpdateInput("::name::", FakeUuid.uuid(5), true)
			);

			assertEquals(expectedCategory, category);
		}

		@Test
		void given_update_when_entity_is_not_available_then_expect_error() throws QueryExecuteException {
			when(this.categoryRepository.update(any(), any())).thenReturn(4);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(
					FakeUuid.uuid(5),
					new CategoryUpdateInput("::name::", FakeUuid.uuid(9), false)
				)
			);
		}
	}

	@Nested
	class IsValid {

		@InjectMocks
		private LocalCategoryRepository repository;

		@Mock
		private Repository<CategoryEntity> categoryRepository;

		@Test
		void given_input_then_find_how_many_categories() {
			this.repository.isValid(FakeUuid.uuid(7));

			verify(this.categoryRepository).count(any());
		}

		@Test
		void given_input_when_there_is_at_least_one_category_then_return_true() {
			when(this.categoryRepository.count(any())).thenReturn(1L);

			assertTrue(this.repository.isValid(FakeUuid.uuid(3)));
		}

		@Test
		void given_input_when_there_is_not_categories_available_then_return_false() {
			when(this.categoryRepository.count(any())).thenReturn(0L);

			assertFalse(this.repository.isValid(FakeUuid.uuid(4)));
		}
	}

}


