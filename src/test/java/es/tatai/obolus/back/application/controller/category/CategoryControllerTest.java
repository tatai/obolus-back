package es.tatai.obolus.back.application.controller.category;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.application.request.CategoryGroupOnRequest;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.CategoryBuilder;
import es.tatai.obolus.back.domain.model.CategoryGroupBuilder;
import es.tatai.obolus.back.domain.model.CategoryUpdateInput;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryControllerTest {

	@Nested
	class ListCategories {

		@InjectMocks
		private CategoryController controller;

		@Mock
		private CategoryRepository categoryRepository;

		@Mock
		private CategoryResponseMapper categoryResponseMapper;

		@Test
		void given_request_then_load_categories() {
			this.controller.list();

			verify(this.categoryRepository).findAll();
		}

		@Test
		void given_request_when_categories_are_loaded_then_map_them() {
			when(this.categoryRepository.findAll())
				.thenReturn(Arrays.asList(
					new CategoryBuilder().build(8),
					new CategoryBuilder().build(6)
				));

			this.controller.list();

			verify(this.categoryResponseMapper).map(new CategoryBuilder().build(8));
			verify(this.categoryResponseMapper).map(new CategoryBuilder().build(6));
		}

		@Test
		void given_request_when_categories_are_available_then_return_them() {
			when(this.categoryRepository.findAll())
				.thenReturn(new CategoryBuilder().buildList(2));
			when(this.categoryResponseMapper.map(any()))
				.thenReturn(new CategoryResponseBuilder().build(8))
				.thenReturn(new CategoryResponseBuilder().build(6));

			ResponseEntity<CategoryListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CategoryListResponse(
					Arrays.asList(
						new CategoryResponseBuilder().build(8),
						new CategoryResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class ListCategoriesByCategoryGroup {

		@InjectMocks
		private CategoryController controller;

		@Mock
		private CategoryRepository categoryRepository;

		@Mock
		private CategoryResponseMapper categoryResponseMapper;

		@Test
		void given_category_group_then_load_categories() {
			this.controller.listByCategoryGroup(new CategoryGroupBuilder().build(5));

			verify(this.categoryRepository).findAllByCategoryGroupId(new CategoryGroupBuilder().build(5).id());
		}

		@Test
		void given_category_group_when_categories_are_loaded_then_map_them() {
			when(this.categoryRepository.findAllByCategoryGroupId(any()))
				.thenReturn(Arrays.asList(
					new CategoryBuilder().build(8),
					new CategoryBuilder().build(6)
				));

			this.controller.listByCategoryGroup(new CategoryGroupBuilder().build(5));

			verify(this.categoryResponseMapper).map(new CategoryBuilder().build(8));
			verify(this.categoryResponseMapper).map(new CategoryBuilder().build(6));
		}

		@Test
		void given_category_group_when_categories_are_available_then_return_them() {
			when(this.categoryRepository.findAllByCategoryGroupId(any()))
				.thenReturn(new CategoryBuilder().buildList(2));
			when(this.categoryResponseMapper.map(any()))
				.thenReturn(new CategoryResponseBuilder().build(8))
				.thenReturn(new CategoryResponseBuilder().build(6));

			ResponseEntity<CategoryListResponse> response = this.controller.listByCategoryGroup(new CategoryGroupBuilder().build(
				5));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CategoryListResponse(
					Arrays.asList(
						new CategoryResponseBuilder().build(8),
						new CategoryResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Detail {

		@InjectMocks
		private CategoryController controller;

		@Mock
		private CategoryResponseMapper categoryResponseMapper;

		@Test
		void given_category_then_map_it() {
			this.controller.detail(new CategoryBuilder().build(8));

			verify(this.categoryResponseMapper).map(new CategoryBuilder().build(8));
		}

		@Test
		void given_category_then_return_data() {
			when(this.categoryResponseMapper.map(any())).thenReturn(new CategoryResponseBuilder().build(5));

			ResponseEntity<CategoryResponse> response = this.controller.detail(new CategoryBuilder().build(8));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new CategoryResponseBuilder().build(5), response.getBody());
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private CategoryController controller;

		@Mock
		private CategoryRepository categoryRepository;

		@Mock
		private CategoryResponseMapper categoryResponseMapper;

		@Test
		void given_request_then_create_category() throws ResourceCreateException {
			when(this.categoryRepository.create(any(), any())).thenReturn(new CategoryBuilder().build(2));

			this.controller.create(new CategoryCreateRequest().setName("::name::")
				.setCategoryGroup(CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(5))));

			verify(this.categoryRepository).create("::name::", new CategoryGroupBuilder().build(5));
		}

		@Test
		void given_request_when_category_is_created_then_map_it() throws ResourceCreateException {
			when(this.categoryRepository.create(any(), any())).thenReturn(new CategoryBuilder().build(7));

			this.controller.create(new CategoryCreateRequestBuilder().build(6));

			verify(this.categoryResponseMapper).map(new CategoryBuilder().build(7));
		}

		@Test
		void given_request_when_category_is_ready_then_return_it() throws ResourceCreateException {
			when(this.categoryRepository.create(any(), any())).thenReturn(new CategoryBuilder().build(2));
			when(this.categoryResponseMapper.map(any())).thenReturn(new CategoryResponseBuilder().build(5));

			ResponseEntity<CategoryResponse> response = this.controller.create(new CategoryCreateRequestBuilder().build(
				6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new CategoryResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_category_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.categoryRepository.create(any(), any())).thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new CategoryCreateRequestBuilder().build(6))
			);
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private CategoryController controller;

		@Mock
		private CategoryRepository categoryRepository;

		@Mock
		private CategoryResponseMapper categoryResponseMapper;

		@Test
		void given_request_then_update_category() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryRepository.update(any(), any())).thenReturn(new CategoryBuilder().build(5));

			this.controller.update(
				FakeUuid.uuid(3),
				new CategoryUpdateRequest().setName("::name::")
					.setCategoryGroup(CategoryGroupOnRequest.available(new CategoryGroupBuilder().build(7)))
					.setExpense(false)
			);

			verify(this.categoryRepository).update(
				FakeUuid.uuid(3),
				new CategoryUpdateInput("::name::", FakeUuid.uuid(7), false)
			);
		}

		@Test
		void given_request_when_category_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryRepository.update(any(), any())).thenReturn(new CategoryBuilder().build(7));

			this.controller.update(FakeUuid.uuid(3), new CategoryUpdateRequestBuilder().build(3));

			verify(this.categoryResponseMapper).map(new CategoryBuilder().build(7));
		}

		@Test
		void given_request_when_category_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryRepository.update(any(), any())).thenReturn(new CategoryBuilder().build(7));
			when(this.categoryResponseMapper.map(any())).thenReturn(new CategoryResponseBuilder().build(5));

			ResponseEntity<CategoryResponse> response = this.controller.update(
				FakeUuid.uuid(3),
				new CategoryUpdateRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new CategoryResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_category_update_throws_error_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryRepository.update(any(), any())).thenThrow(ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.update(FakeUuid.uuid(8), new CategoryUpdateRequestBuilder().build(4))
			);
		}

		@Test
		void given_request_when_category_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryRepository.update(any(), any())).thenThrow(ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.update(FakeUuid.uuid(6), new CategoryUpdateRequestBuilder().build(2))
			);
		}
	}

}

