package es.tatai.accounting.back.application.controller.account;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.domain.repository.AccountRepository;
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
class AccountControllerTest {

	@Nested
	class ListAccounts {
		@InjectMocks
		private AccountController controller;

		@Mock
		private AccountRepository accountRepository;

		@Mock
		private AccountResponseMapper accountResponseMapper;

		@Test
		void given_request_then_load_accounts() {
			this.controller.list();

			verify(this.accountRepository).findAll();
		}

		@Test
		void given_request_when_accounts_are_loaded_then_map_them() {
			when(this.accountRepository.findAll())
				.thenReturn(Arrays.asList(
					new AccountBuilder().build(8),
					new AccountBuilder().build(6)
				));

			this.controller.list();

			verify(this.accountResponseMapper).map(new AccountBuilder().build(8));
			verify(this.accountResponseMapper).map(new AccountBuilder().build(6));
		}

		@Test
		void given_request_when_accounts_are_available_then_return_them() {
			when(this.accountRepository.findAll())
				.thenReturn(new AccountBuilder().buildList(2));
			when(this.accountResponseMapper.map(any()))
				.thenReturn(new AccountResponseBuilder().build(8))
				.thenReturn(new AccountResponseBuilder().build(6));

			ResponseEntity<AccountListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new AccountListResponse(
					Arrays.asList(
						new AccountResponseBuilder().build(8),
						new AccountResponseBuilder().build(6)
					)
				),
				response.getBody()
			);
		}
	}

	@Nested
	class Detail {

		@InjectMocks
		private AccountController controller;

		@Mock
		private AccountResponseMapper accountResponseMapper;

		@Test
		void given_account_then_map_it() {
			this.controller.detail(new AccountBuilder().build(8));

			verify(this.accountResponseMapper).map(new AccountBuilder().build(8));
		}

		@Test
		void given_account_then_return_data() {
			when(this.accountResponseMapper.map(any())).thenReturn(new AccountResponseBuilder().build(5));

			ResponseEntity<AccountResponse> response = this.controller.detail(new AccountBuilder().build(8));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new AccountResponseBuilder().build(5), response.getBody());
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private AccountController controller;

		@Mock
		private AccountRepository accountRepository;

		@Mock
		private AccountResponseMapper accountResponseMapper;

		@Test
		void given_request_then_create_account() throws ResourceCreateException {
			when(this.accountRepository.create(any())).thenReturn(new AccountBuilder().build(2));

			this.controller.create(new AccountCreateRequest().setName("::name::"));

			verify(this.accountRepository).create("::name::");
		}

		@Test
		void given_request_when_account_is_created_then_map_it() throws ResourceCreateException {
			when(this.accountRepository.create(any())).thenReturn(new AccountBuilder().build(7));

			this.controller.create(new AccountCreateRequestBuilder().build(6));

			verify(this.accountResponseMapper).map(new AccountBuilder().build(7));
		}

		@Test
		void given_request_when_account_is_ready_then_return_it() throws ResourceCreateException {
			when(this.accountRepository.create(any())).thenReturn(new AccountBuilder().build(2));
			when(this.accountResponseMapper.map(any())).thenReturn(new AccountResponseBuilder().build(5));

			ResponseEntity<AccountResponse> response = this.controller.create(new AccountCreateRequestBuilder().build(6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new AccountResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_account_creation_throws_error_then_expect_error() throws ResourceCreateException {
			when(this.accountRepository.create(any())).thenThrow(ResourceCreateException.class);

			assertThrows(
				ResourceCreateException.class,
				() -> this.controller.create(new AccountCreateRequestBuilder().build(6))
			);
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private AccountController controller;

		@Mock
		private AccountRepository accountRepository;

		@Mock
		private AccountResponseMapper accountResponseMapper;

		@Test
		void given_request_then_update_account() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenReturn(new AccountBuilder().build(5));

			this.controller.update(FakeUuid.uuid(3), new AccountUpdateRequest().setName("::name::"));

			verify(this.accountRepository).update(FakeUuid.uuid(3), "::name::");
		}

		@Test
		void given_request_when_account_is_updated_then_map_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenReturn(new AccountBuilder().build(7));

			this.controller.update(FakeUuid.uuid(3), new AccountUpdateRequestBuilder().build(3));

			verify(this.accountResponseMapper).map(new AccountBuilder().build(7));
		}

		@Test
		void given_request_when_account_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenReturn(new AccountBuilder().build(7));
			when(this.accountResponseMapper.map(any())).thenReturn(new AccountResponseBuilder().build(5));

			ResponseEntity<AccountResponse> response = this.controller.update(
				FakeUuid.uuid(3),
				new AccountUpdateRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new AccountResponseBuilder().build(5), response.getBody());
		}

		@Test
		void given_request_when_account_update_throws_error_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenThrow(ResourceUpdateException.class);

			assertThrows(
				ResourceUpdateException.class,
				() -> this.controller.update(FakeUuid.uuid(8), new AccountUpdateRequestBuilder().build(4))
			);
		}

		@Test
		void given_request_when_account_is_not_available_then_expect_error() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenThrow(ResourceNotAvailableException.class);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.controller.update(FakeUuid.uuid(6), new AccountUpdateRequestBuilder().build(2))
			);
		}
	}

}
