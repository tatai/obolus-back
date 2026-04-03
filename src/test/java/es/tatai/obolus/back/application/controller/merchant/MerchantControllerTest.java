package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.application.configuration.properties.AppProperties;
import es.tatai.obolus.back.application.configuration.properties.MerchantsProperties;
import es.tatai.obolus.back.domain.exception.ResourceCreateException;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantBuilder;
import es.tatai.obolus.back.domain.model.MerchantFilter;
import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.use_case.merchant.ListMerchantsUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MerchantControllerTest {

	@Nested
	class ListMerchants {

		private MerchantController controller;

		@Mock
		private ListMerchantsUseCase listMerchantsUseCase;

		@Mock
		private MerchantListResponseMapper merchantListResponseMapper;

		@Mock
		private AppProperties appProperties;

		@BeforeEach
		void setUp() {
			this.controller = new MerchantController(
				this.listMerchantsUseCase,
				null,
				null,
				this.merchantListResponseMapper,
				this.appProperties
			);
			when(this.appProperties.getMerchants()).thenReturn(new MerchantsProperties().setPageSize(25));
			when(this.listMerchantsUseCase.execute(anyInt(), anyInt(), any()))
				.thenReturn(new Page<>(List.of(), 0, 0, 0));
		}

		@Test
		void given_request_then_execute_use_case_with_filter() {
			this.controller.list(0, "::name::");

			verify(this.listMerchantsUseCase).execute(0, 25, new MerchantFilter(Optional.of("::name::")));
		}

		@Test
		void given_request_without_name_then_execute_use_case_with_empty_filter() {
			this.controller.list(2, null);

			verify(this.listMerchantsUseCase).execute(2, 25, new MerchantFilter(Optional.empty()));
		}

		@Test
		void given_request_when_use_case_returns_page_then_map_it() {
			Page<Merchant> page = new Page<>(new MerchantBuilder().buildList(3), 1, 4, 9L);
			when(this.listMerchantsUseCase.execute(anyInt(), anyInt(), any())).thenReturn(page);

			this.controller.list(1, null);

			verify(this.merchantListResponseMapper).map(page);
		}

		@Test
		void given_request_when_merchants_are_available_then_return_them() {
			when(this.merchantListResponseMapper.map(any()))
				.thenReturn(new MerchantListResponseBuilder().build(4));

			ResponseEntity<MerchantListResponse> response = this.controller.list(0, null);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new MerchantListResponseBuilder().build(4), response.getBody());
		}
	}

	@Nested
	class Detail {

		@InjectMocks
		private MerchantController controller;

		@Mock
		private MerchantResponseMapper merchantResponseMapper;

		@Test
		void given_merchant_then_map_it() {
			this.controller.detail(new MerchantBuilder().build(8));

			verify(this.merchantResponseMapper).map(new MerchantBuilder().build(8));
		}

		@Test
		void given_merchant_then_return_data() {
			when(this.merchantResponseMapper.map(any())).thenReturn(new MerchantResponseBuilder().build(5));

			ResponseEntity<MerchantResponse> response = this.controller.detail(new MerchantBuilder().build(8));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new MerchantResponseBuilder().build(5), response.getBody());
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private MerchantController controller;

		@Mock
		private MerchantRepository merchantRepository;

		@Mock
		private MerchantResponseMapper merchantResponseMapper;

		@Test
		void given_request_then_create_merchant() throws ResourceCreateException {
			when(this.merchantRepository.create(any())).thenReturn(new MerchantBuilder().build(2));

			this.controller.create(new MerchantCreateRequest().setName("::name::"));

			verify(this.merchantRepository).create("::name::");
		}

		@Test
		void given_request_when_merchant_is_created_then_map_it() throws ResourceCreateException {
			when(this.merchantRepository.create(any())).thenReturn(new MerchantBuilder().build(7));

			this.controller.create(new MerchantCreateRequestBuilder().build(6));

			verify(this.merchantResponseMapper).map(new MerchantBuilder().build(7));
		}

		@Test
		void given_request_when_merchant_is_ready_then_return_it() throws ResourceCreateException {
			when(this.merchantRepository.create(any())).thenReturn(new MerchantBuilder().build(2));
			when(this.merchantResponseMapper.map(any())).thenReturn(new MerchantResponseBuilder().build(5));

			ResponseEntity<MerchantResponse> response = this.controller.create(new MerchantCreateRequestBuilder().build(
				6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new MerchantResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_merchant_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.merchantRepository.create(any())).thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new MerchantCreateRequestBuilder().build(6))
			);
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private MerchantController controller;

		@Mock
		private MerchantRepository merchantRepository;

		@Mock
		private MerchantResponseMapper merchantResponseMapper;

		@Test
		void given_request_then_update_merchant() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any())).thenReturn(new MerchantBuilder().build(5));

			this.controller.update(
				FakeUuid.uuid(3),
				new MerchantUpdateRequest().setName("::name::")
			);

			verify(this.merchantRepository).update(FakeUuid.uuid(3), "::name::");
		}

		@Test
		void given_request_when_merchant_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any())).thenReturn(new MerchantBuilder().build(7));

			this.controller.update(FakeUuid.uuid(3), new MerchantUpdateRequestBuilder().build(3));

			verify(this.merchantResponseMapper).map(new MerchantBuilder().build(7));
		}

		@Test
		void given_request_when_merchant_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any())).thenReturn(new MerchantBuilder().build(7));
			when(this.merchantResponseMapper.map(any())).thenReturn(new MerchantResponseBuilder().build(5));

			ResponseEntity<MerchantResponse> response = this.controller.update(
				FakeUuid.uuid(3),
				new MerchantUpdateRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new MerchantResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_merchant_update_throws_error_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any())).thenThrow(ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.update(FakeUuid.uuid(8), new MerchantUpdateRequestBuilder().build(4))
			);
		}

		@Test
		void given_request_when_merchant_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any())).thenThrow(ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.update(FakeUuid.uuid(6), new MerchantUpdateRequestBuilder().build(2))
			);
		}
	}

}
