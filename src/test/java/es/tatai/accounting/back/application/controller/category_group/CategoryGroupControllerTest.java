package es.tatai.accounting.back.application.controller.category_group;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.CategoryGroupBuilder;
import es.tatai.accounting.back.domain.repository.CategoryGroupRepository;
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
class CategoryGroupControllerTest {

	@Nested
	class ListCategoryGroups {
		@InjectMocks
		private CategoryGroupController controller;

		@Mock
		private CategoryGroupRepository categoryGroupRepository;

		@Mock
		private CategoryGroupResponseMapper categoryGroupResponseMapper;

		@Test
		void given_request_then_load_category_groups() {
			this.controller.list();

			verify(this.categoryGroupRepository).findAll();
		}

		@Test
		void given_request_when_category_groups_are_loaded_then_map_them() {
			when(this.categoryGroupRepository.findAll())
				.thenReturn(Arrays.asList(
					new CategoryGroupBuilder().build(8),
					new CategoryGroupBuilder().build(6)
				));

			this.controller.list();

			verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(8));
			verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(6));
		}

		@Test
		void given_request_when_category_groups_are_available_then_return_them() {
			when(this.categoryGroupRepository.findAll())
				.thenReturn(new CategoryGroupBuilder().buildList(2));
			when(this.categoryGroupResponseMapper.map(any()))
				.thenReturn(new CategoryGroupResponseBuilder().build(8))
				.thenReturn(new CategoryGroupResponseBuilder().build(6));

			ResponseEntity<CategoryGroupListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new CategoryGroupListResponse(
					Arrays.asList(
						new CategoryGroupResponseBuilder().build(8),
						new CategoryGroupResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Detail {

		@InjectMocks
		private CategoryGroupController controller;

		@Mock
		private CategoryGroupResponseMapper categoryGroupResponseMapper;

		@Test
		void given_category_group_then_map_it() {
			this.controller.detail(new CategoryGroupBuilder().build(8));

			verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(8));
		}

		@Test
		void given_category_group_then_return_data() {
			when(this.categoryGroupResponseMapper.map(any())).thenReturn(new CategoryGroupResponseBuilder().build(5));

			ResponseEntity<CategoryGroupResponse> response = this.controller.detail(new CategoryGroupBuilder().build(8));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new CategoryGroupResponseBuilder().build(5), response.getBody());
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private CategoryGroupController controller;

		@Mock
		private CategoryGroupRepository categoryGroupRepository;

		@Mock
		private CategoryGroupResponseMapper categoryGroupResponseMapper;

		@Test
		void given_request_then_create_category_group() throws ResourceCreateException {
			when(this.categoryGroupRepository.create(any())).thenReturn(new CategoryGroupBuilder().build(2));

			this.controller.create(new CategoryGroupCreateRequest().setName("::name::"));

			verify(this.categoryGroupRepository).create("::name::");
		}

		@Test
		void given_request_when_category_group_is_created_then_map_it() throws ResourceCreateException {
			when(this.categoryGroupRepository.create(any())).thenReturn(new CategoryGroupBuilder().build(7));

			this.controller.create(new CategoryGroupCreateRequestBuilder().build(6));

			verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(7));
		}

		@Test
		void given_request_when_category_group_is_ready_then_return_it() throws ResourceCreateException {
			when(this.categoryGroupRepository.create(any())).thenReturn(new CategoryGroupBuilder().build(2));
			when(this.categoryGroupResponseMapper.map(any())).thenReturn(new CategoryGroupResponseBuilder().build(5));

			ResponseEntity<CategoryGroupResponse> response = this.controller.create(new CategoryGroupCreateRequestBuilder().build(
				6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new CategoryGroupResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_category_group_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.categoryGroupRepository.create(any())).thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new CategoryGroupCreateRequestBuilder().build(6))
			);
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private CategoryGroupController controller;

		@Mock
		private CategoryGroupRepository categoryGroupRepository;

		@Mock
		private CategoryGroupResponseMapper categoryGroupResponseMapper;

		@Test
		void given_request_then_update_category_group() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryGroupRepository.update(any(), any())).thenReturn(new CategoryGroupBuilder().build(5));

			this.controller.update(FakeUuid.uuid(3), new CategoryGroupUpdateRequest().setName("::name::"));

			verify(this.categoryGroupRepository).update(FakeUuid.uuid(3), "::name::");
		}

		@Test
		void given_request_when_category_group_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryGroupRepository.update(any(), any())).thenReturn(new CategoryGroupBuilder().build(7));

			this.controller.update(FakeUuid.uuid(3), new CategoryGroupUpdateRequestBuilder().build(3));

			verify(this.categoryGroupResponseMapper).map(new CategoryGroupBuilder().build(7));
		}

		@Test
		void given_request_when_category_group_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryGroupRepository.update(any(), any())).thenReturn(new CategoryGroupBuilder().build(7));
			when(this.categoryGroupResponseMapper.map(any())).thenReturn(new CategoryGroupResponseBuilder().build(5));

			ResponseEntity<CategoryGroupResponse> response = this.controller.update(
				FakeUuid.uuid(3),
				new CategoryGroupUpdateRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new CategoryGroupResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_category_group_update_throws_error_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryGroupRepository.update(any(), any())).thenThrow(ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.update(FakeUuid.uuid(8), new CategoryGroupUpdateRequestBuilder().build(4))
			);
		}

		@Test
		void given_request_when_category_group_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.categoryGroupRepository.update(any(), any())).thenThrow(ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.update(FakeUuid.uuid(6), new CategoryGroupUpdateRequestBuilder().build(2))
			);
		}
	}

}

