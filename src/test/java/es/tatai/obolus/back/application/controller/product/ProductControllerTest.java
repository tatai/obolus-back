package es.tatai.obolus.back.application.controller.product;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.ProductBuilder;
import es.tatai.obolus.back.domain.model.ProductConfigurationBuilder;
import es.tatai.obolus.back.domain.model.UpdateProductFileConfigurationInput;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.use_case.product.UpdateProductFileConfigurationUseCase;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Optional;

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

			this.controller.update(
				FakeUuid.uuid(3),
				new ProductUpdateRequest().setName("::name::").setAccountId(FakeUuid.uuid(7))
			);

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

	@Nested
	class GetFileConfiguration {

		@InjectMocks
		private ProductController controller;

		@Mock
		private ProductRepository productRepository;

		@Mock
		private ProductFileConfigurationResponseMapper productFileConfigurationResponseMapper;

		@Test
		void given_id_then_load_configuration() throws ResourceNotAvailableException {
			when(this.productRepository.configuration(any())).thenReturn(Optional.of(new ProductConfigurationBuilder().build(
				4)));
			when(this.productFileConfigurationResponseMapper.map(any())).thenReturn(new ProductFileConfigurationResponseBuilder().build(
				8));

			this.controller.getFileConfiguration(FakeUuid.uuid(2));

			verify(this.productRepository).configuration(FakeUuid.uuid(2));
		}

		@Test
		void given_id_when_configuration_is_available_then_map_it() throws ResourceNotAvailableException {
			when(this.productRepository.configuration(any())).thenReturn(Optional.of(new ProductConfigurationBuilder().build(
				6)));
			when(this.productFileConfigurationResponseMapper.map(any())).thenReturn(new ProductFileConfigurationResponseBuilder().build(
				3));

			this.controller.getFileConfiguration(FakeUuid.uuid(5));

			verify(this.productFileConfigurationResponseMapper).map(new ProductConfigurationBuilder().build(6));
		}

		@Test
		void given_id_when_configuration_is_available_then_return_it() throws ResourceNotAvailableException {
			when(this.productRepository.configuration(any())).thenReturn(Optional.of(new ProductConfigurationBuilder().build(
				3)));
			when(this.productFileConfigurationResponseMapper.map(any())).thenReturn(new ProductFileConfigurationResponseBuilder().build(
				7));

			ResponseEntity<ProductFileConfigurationResponse> response = this.controller.getFileConfiguration(FakeUuid.uuid(
				9));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new ProductFileConfigurationResponseBuilder().build(7), response.getBody());
		}

		@Test
		void given_id_when_configuration_is_not_available_then_expect_error() {
			when(this.productRepository.configuration(any())).thenReturn(Optional.empty());

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.getFileConfiguration(FakeUuid.uuid(1))
			);
		}
	}

	@Nested
	class UpdateFileConfiguration {

		@InjectMocks
		private ProductController controller;

		@Mock
		private UpdateProductFileConfigurationUseCase updateProductFileConfigurationUseCase;

		@Mock
		private ProductFileConfigurationResponseMapper productFileConfigurationResponseMapper;

		@Test
		void given_csv_request_then_pass_input_to_use_case() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.updateProductFileConfigurationUseCase.execute(
				any(),
				any(),
				any()
			)).thenReturn(new ProductConfigurationBuilder().build(3));

			this.controller.updateFileConfiguration(
				FakeUuid.uuid(4),
				new ProductFileConfigurationRequest()
					.setFileType("csv")
					.setStartRow(1)
					.setDateColumn(2)
					.setTextColumn(3)
					.setAmountColumn(4)
					.setSeparator(",")
			);

			verify(this.updateProductFileConfigurationUseCase).execute(
				FakeUuid.uuid(4),
				"csv",
				new UpdateProductFileConfigurationInput(1, 2, 3, 4, ",", Optional.empty())
			);
		}

		@Test
		void given_xlsx_request_then_pass_input_with_null_fields_to_use_case() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.updateProductFileConfigurationUseCase.execute(
				any(),
				any(),
				any()
			)).thenReturn(new ProductConfigurationBuilder().build(7));

			this.controller.updateFileConfiguration(
				FakeUuid.uuid(9),
				new ProductFileConfigurationRequest()
					.setFileType("xlsx")
					.setStartRow(5)
					.setDateColumn(6)
					.setTextColumn(7)
					.setAmountColumn(8)
			);

			verify(this.updateProductFileConfigurationUseCase).execute(
				FakeUuid.uuid(9),
				"xlsx",
				new UpdateProductFileConfigurationInput(5, 6, 7, 8, null, Optional.empty())
			);
		}

		@Test
		void given_request_when_configuration_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.updateProductFileConfigurationUseCase.execute(
				any(),
				any(),
				any()
			)).thenReturn(new ProductConfigurationBuilder().build(5));

			this.controller.updateFileConfiguration(
				FakeUuid.uuid(2),
				new ProductFileConfigurationRequestBuilder().build(6)
			);

			verify(this.productFileConfigurationResponseMapper).map(new ProductConfigurationBuilder().build(5));
		}

		@Test
		void given_request_when_configuration_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.updateProductFileConfigurationUseCase.execute(
				any(),
				any(),
				any()
			)).thenReturn(new ProductConfigurationBuilder().build(2));
			when(this.productFileConfigurationResponseMapper.map(any())).thenReturn(new ProductFileConfigurationResponseBuilder().build(
				9));

			ResponseEntity<ProductFileConfigurationResponse> response = this.controller.updateFileConfiguration(
				FakeUuid.uuid(7),
				new ProductFileConfigurationRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new ProductFileConfigurationResponseBuilder().build(9), response.getBody());
		}

		@Test
		void given_request_when_update_throws_error_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.updateProductFileConfigurationUseCase.execute(any(), any(), any())).thenThrow(
				ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.updateFileConfiguration(
					FakeUuid.uuid(8),
					new ProductFileConfigurationRequestBuilder().build(1)
				)
			);
		}

		@Test
		void given_request_when_product_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.updateProductFileConfigurationUseCase.execute(any(), any(), any())).thenThrow(
				ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.updateFileConfiguration(
					FakeUuid.uuid(6),
					new ProductFileConfigurationRequestBuilder().build(4)
				)
			);
		}
	}

}



