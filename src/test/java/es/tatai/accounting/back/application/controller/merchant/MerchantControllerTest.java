package es.tatai.accounting.back.application.controller.merchant;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.MerchantBuilder;
import es.tatai.accounting.back.domain.repository.MerchantRepository;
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
class MerchantControllerTest {

	@Nested
	class ListMerchants {
		@InjectMocks
		private MerchantController controller;

		@Mock
		private MerchantRepository merchantRepository;

		@Mock
		private MerchantResponseMapper merchantResponseMapper;

		@Test
		void given_request_then_load_merchants() {
			this.controller.list();

			verify(this.merchantRepository).findAll();
		}

		@Test
		void given_request_when_merchants_are_loaded_then_map_them() {
			when(this.merchantRepository.findAll())
				.thenReturn(Arrays.asList(
					new MerchantBuilder().build(8),
					new MerchantBuilder().build(6)
				));

			this.controller.list();

			verify(this.merchantResponseMapper).map(new MerchantBuilder().build(8));
			verify(this.merchantResponseMapper).map(new MerchantBuilder().build(6));
		}

		@Test
		void given_request_when_merchants_are_available_then_return_them() {
			when(this.merchantRepository.findAll())
				.thenReturn(new MerchantBuilder().buildList(2));
			when(this.merchantResponseMapper.map(any()))
				.thenReturn(new MerchantResponseBuilder().build(8))
				.thenReturn(new MerchantResponseBuilder().build(6));

			ResponseEntity<MerchantListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new MerchantListResponse(
					Arrays.asList(
						new MerchantResponseBuilder().build(8),
						new MerchantResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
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
			when(this.merchantRepository.create(any(), any())).thenReturn(new MerchantBuilder().build(2));

			this.controller.create(new MerchantCreateRequest().setName("::name::").setLabel("::label::"));

			verify(this.merchantRepository).create("::name::", "::label::");
		}

		@Test
		void given_request_when_merchant_is_created_then_map_it() throws ResourceCreateException {
			when(this.merchantRepository.create(any(), any())).thenReturn(new MerchantBuilder().build(7));

			this.controller.create(new MerchantCreateRequestBuilder().build(6));

			verify(this.merchantResponseMapper).map(new MerchantBuilder().build(7));
		}

		@Test
		void given_request_when_merchant_is_ready_then_return_it() throws ResourceCreateException {
			when(this.merchantRepository.create(any(), any())).thenReturn(new MerchantBuilder().build(2));
			when(this.merchantResponseMapper.map(any())).thenReturn(new MerchantResponseBuilder().build(5));

			ResponseEntity<MerchantResponse> response = this.controller.create(new MerchantCreateRequestBuilder().build(
				6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new MerchantResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_merchant_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.merchantRepository.create(any(), any())).thenThrow(ResourceCreateException.class);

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
			when(this.merchantRepository.update(any(), any(), any())).thenReturn(new MerchantBuilder().build(5));

			this.controller.update(
				FakeUuid.uuid(3),
				new MerchantUpdateRequest().setName("::name::").setLabel("::label::")
			);

			verify(this.merchantRepository).update(FakeUuid.uuid(3), "::name::", "::label::");
		}

		@Test
		void given_request_when_merchant_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any(), any())).thenReturn(new MerchantBuilder().build(7));

			this.controller.update(FakeUuid.uuid(3), new MerchantUpdateRequestBuilder().build(3));

			verify(this.merchantResponseMapper).map(new MerchantBuilder().build(7));
		}

		@Test
		void given_request_when_merchant_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any(), any())).thenReturn(new MerchantBuilder().build(7));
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
			when(this.merchantRepository.update(any(), any(), any())).thenThrow(ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.update(FakeUuid.uuid(8), new MerchantUpdateRequestBuilder().build(4))
			);
		}

		@Test
		void given_request_when_merchant_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.merchantRepository.update(any(), any(), any())).thenThrow(ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.update(FakeUuid.uuid(6), new MerchantUpdateRequestBuilder().build(2))
			);
		}
	}

}
