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

		@Test
		void given_request_then_load_origins() {
			this.controller.list();

			verify(this.accountRepository).findAll();
		}

		@Test
		void given_request_when_origins_are_available_then_return_them() {
			when(this.accountRepository.findAll())
				.thenReturn(Arrays.asList(
					new Account(FakeUuid.uuid(8), "::name-1::", FakeClock.dateTime(7)),
					new Account(FakeUuid.uuid(6), "::name-2::", FakeClock.dateTime(4))
				));

			ResponseEntity<AccountListResponse> response = this.controller.list();

			assertEquals(200, response.getStatusCode().value());
			assertEquals(
				new AccountListResponse(
					Arrays.asList(
						new AccountResponse(FakeUuid.uuid(8), "::name-1::"),
						new AccountResponse(FakeUuid.uuid(6), "::name-2::")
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

		@Test
		void given_account_then_return_data() {
			ResponseEntity<AccountResponse> response = this.controller.detail(
				new Account(
					FakeUuid.uuid(8),
					"::name::",
					FakeClock.dateTime(1)
				)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new AccountResponse(FakeUuid.uuid(8), "::name::"), response.getBody());
		}
	}

	@Nested
	class Create {

		@InjectMocks
		private AccountController controller;

		@Mock
		private AccountRepository accountRepository;

		@Test
		void given_request_then_create_account() throws ResourceCreateException {
			when(this.accountRepository.create(any())).thenReturn(new AccountBuilder().build(2));

			this.controller.create(new AccountCreateRequest().setName("::name::"));

			verify(this.accountRepository).create("::name::");
		}

		@Test
		void given_request_when_account_is_ready_then_return_it() throws ResourceCreateException {
			when(this.accountRepository.create(any())).thenReturn(new Account(
				FakeUuid.uuid(2),
				"::name::",
				FakeClock.dateTime(3)
			));

			ResponseEntity<AccountResponse> response = this.controller.create(new AccountCreateRequestBuilder().build(6));

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new AccountResponse(FakeUuid.uuid(2), "::name::"), response.getBody());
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

		@Test
		void given_request_then_update_account() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenReturn(new AccountBuilder().build(5));

			this.controller.update(FakeUuid.uuid(3), new AccountUpdateRequest().setName("::name::"));

			verify(this.accountRepository).update(FakeUuid.uuid(3), "::name::");
		}

		@Test
		void given_request_when_account_is_updated_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenReturn(new Account(
				FakeUuid.uuid(7),
				"::updated-name::",
				FakeClock.dateTime(1)
			));

			ResponseEntity<AccountResponse> response = this.controller.update(
				FakeUuid.uuid(3),
				new AccountUpdateRequestBuilder().build(3)
			);

			assertEquals(200, response.getStatusCode().value());
			assertEquals(new AccountResponse(FakeUuid.uuid(7), "::updated-name::"), response.getBody());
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
