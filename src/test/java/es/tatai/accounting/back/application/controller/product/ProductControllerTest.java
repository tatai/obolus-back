package es.tatai.accounting.back.application.controller.product;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.domain.repository.ProductRepository;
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
class ProductControllerTest {

	@Nested
	class ListProducts {

		@InjectMocks
		private ProductController controller;

		@Mock
		private ProductRepository productRepository;

		@Mock
		private ProductResponseMapper productResponseMapper;

		@Test
		void given_request_then_load_products() {
			this.controller.list();

			verify(this.productRepository).findAll();
		}

		@Test
		void given_request_when_products_are_loaded_then_map_them() {
			when(this.productRepository.findAll())
				.thenReturn(Arrays.asList(
					new ProductBuilder().build(8),
					new ProductBuilder().build(6)
				));

			this.controller.list();

			verify(this.productResponseMapper).map(new ProductBuilder().build(8));
			verify(this.productResponseMapper).map(new ProductBuilder().build(6));
		}

		@Test
		void given_request_when_products_are_available_then_return_them() {
			when(this.productRepository.findAll())
				.thenReturn(new ProductBuilder().buildList(2));
			when(this.productResponseMapper.map(any()))
				.thenReturn(new ProductResponseBuilder().build(8))
				.thenReturn(new ProductResponseBuilder().build(6));

			ResponseEntity<ProductListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new ProductListResponse(
					Arrays.asList(
						new ProductResponseBuilder().build(8),
						new ProductResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Detail {

		@InjectMocks
		private ProductController controller;

		@Mock
		private ProductResponseMapper productResponseMapper;

		@Test
		void given_product_then_map_it() {
			this.controller.detail(new ProductBuilder().build(8));

			verify(this.productResponseMapper).map(new ProductBuilder().build(8));
		}

		@Test
		void given_product_then_return_data() {
			when(this.productResponseMapper.map(any())).thenReturn(new ProductResponseBuilder().build(5));

			ResponseEntity<ProductResponse> response = this.controller.detail(new ProductBuilder().build(8));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new ProductResponseBuilder().build(5), response.getBody());
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private ProductController controller;

		@Mock
		private ProductRepository productRepository;

		@Mock
		private ProductResponseMapper productResponseMapper;

		@Test
		void given_request_then_create_product() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenReturn(new ProductBuilder().build(2));

			this.controller.create(new ProductCreateRequest().setName("::name::").setAccountId(FakeUuid.uuid(5)));

			verify(this.productRepository).create("::name::", FakeUuid.uuid(5));
		}

		@Test
		void given_request_when_product_is_created_then_map_it() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenReturn(new ProductBuilder().build(7));

			this.controller.create(new ProductCreateRequestBuilder().build(6));

			verify(this.productResponseMapper).map(new ProductBuilder().build(7));
		}

		@Test
		void given_request_when_product_is_ready_then_return_it() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenReturn(new ProductBuilder().build(2));
			when(this.productResponseMapper.map(any())).thenReturn(new ProductResponseBuilder().build(5));

			ResponseEntity<ProductResponse> response = this.controller.create(new ProductCreateRequestBuilder().build(6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new ProductResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_product_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.productRepository.create(any(), any())).thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new ProductCreateRequestBuilder().build(6))
			);
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private ProductController controller;

		@Mock
		private ProductRepository productRepository;

		@Mock
		private ProductResponseMapper productResponseMapper;

		@Test
		void given_request_then_update_product() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.productRepository.update(any(), any(), any())).thenReturn(new ProductBuilder().build(5));

			this.controller.update(FakeUuid.uuid(3), new ProductUpdateRequest().setName("::name::").setAccountId(FakeUuid.uuid(7)));

			verify(this.productRepository).update(FakeUuid.uuid(3), "::name::", FakeUuid.uuid(7));
		}

		@Test
		void given_request_when_product_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.productRepository.update(any(), any(), any())).thenReturn(new ProductBuilder().build(7));

			this.controller.update(FakeUuid.uuid(3), new ProductUpdateRequestBuilder().build(3));

			verify(this.productResponseMapper).map(new ProductBuilder().build(7));
		}

		@Test
		void given_request_when_product_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.productRepository.update(any(), any(), any())).thenReturn(new ProductBuilder().build(7));
			when(this.productResponseMapper.map(any())).thenReturn(new ProductResponseBuilder().build(5));

			ResponseEntity<ProductResponse> response = this.controller.update(
				FakeUuid.uuid(3),
				new ProductUpdateRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new ProductResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_product_update_throws_error_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.productRepository.update(any(), any(), any())).thenThrow(ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.update(FakeUuid.uuid(8), new ProductUpdateRequestBuilder().build(4))
			);
		}

		@Test
		void given_request_when_product_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.productRepository.update(any(), any(), any())).thenThrow(ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.update(FakeUuid.uuid(6), new ProductUpdateRequestBuilder().build(2))
			);
		}
	}

}



