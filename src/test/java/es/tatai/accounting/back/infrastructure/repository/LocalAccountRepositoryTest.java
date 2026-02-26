package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntityBuilder;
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
class LocalAccountRepositoryTest {

	@Nested
	class FindAll {
		@InjectMocks
		private LocalAccountRepository repository;

		@Mock
		private Repository<AccountEntity> accountRepository;

		@Mock
		private AccountMapper accountMapper;

		@Test
		void given_input_then_load_accounts() {
			this.repository.findAll();

			verify(this.accountRepository).execute(any(), eq(AccountEntity.class));
		}

		@Test
		void given_input_when_entities_are_loaded_then_create_accounts() {
			when(this.accountRepository.execute(any(), eq(AccountEntity.class)))
				.thenReturn(Arrays.asList(
					new AccountEntityBuilder().build(7),
					new AccountEntityBuilder().build(4)
				));

			this.repository.findAll();

			verify(this.accountMapper).map(new AccountEntityBuilder().build(7));
			verify(this.accountMapper).map(new AccountEntityBuilder().build(4));
		}

		@Test
		void given_accounts_then_return_them() {
			when(this.accountRepository.execute(any(), eq(AccountEntity.class)))
				.thenReturn(new AccountEntityBuilder().buildList(3));
			when(this.accountMapper.map(any()))
				.thenReturn(new AccountBuilder().build(8))
				.thenReturn(new AccountBuilder().build(5))
				.thenReturn(new AccountBuilder().build(3));

			List<Account> accounts = this.repository.findAll();

			assertEquals(
				Arrays.asList(
					new AccountBuilder().build(8),
					new AccountBuilder().build(5),
					new AccountBuilder().build(3)
				),
				accounts
			);
		}
	}

	@Nested
	class Find {

		@InjectMocks
		private LocalAccountRepository repository;

		@Mock
		private LocalAccountRepositoryHelper localAccountRepositoryHelper;

		@Test
		void given_id_then_find_resource() {
			this.repository.find(FakeUuid.uuid(2));

			verify(this.localAccountRepositoryHelper).find(FakeUuid.uuid(2));
		}

		@Test
		void given_id_when_resource_is_available_then_return_it() {
			when(this.localAccountRepositoryHelper.find(any())).thenReturn(Optional.of(new AccountBuilder().build(7)));

			Optional<Account> account = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.of(new AccountBuilder().build(7)), account);
		}

		@Test
		void given_id_when_resource_is_not_available_then_return_empty() {
			Optional<Account> account = this.repository.find(FakeUuid.uuid(3));

			assertEquals(Optional.empty(), account);
		}

	}

	@Nested
	class Create {

		private LocalAccountRepository repository;

		@Mock
		private Repository<AccountEntity> accountRepository;

		@Mock
		private AccountMapper accountMapper;

		@BeforeEach
		void setUp() {
			this.repository = new LocalAccountRepository(
				this.accountRepository,
				null,
				this.accountMapper,
				Clock.fixed(FakeClock.dateTime(7).toInstant(ZoneOffset.UTC), ZoneId.of("UTC"))
			);
		}

		@Test
		void given_input_then_create_entity() throws ResourceCreateException, QueryInsertException {
			this.repository.create("::name::");

			verify(this.accountRepository).insert(
				new AccountEntity().setName("::name::").setCreatedAt(FakeClock.dateTime(7))
			);
		}

		@Test
		void given_input_when_entity_is_created_then_create_account() throws ResourceCreateException, QueryInsertException {
			when(this.accountRepository.insert(any())).thenReturn(new AccountEntityBuilder().build(3));

			this.repository.create("::name::");

			verify(this.accountMapper).map(new AccountEntityBuilder().build(3));
		}

		@Test
		void given_entity_when_account_is_ready_then_return_it() throws QueryInsertException, ResourceCreateException {
			when(this.accountRepository.insert(any())).thenReturn(new AccountEntityBuilder().build(2));
			when(this.accountMapper.map(any())).thenReturn(new AccountBuilder().build(7));

			Account account = this.repository.create("::name::");

			assertEquals(new AccountBuilder().build(7), account);
		}

		@Test
		void given_input_when_creation_fails_then_expect_exception() throws QueryInsertException {
			when(this.accountRepository.insert(any())).thenThrow(QueryInsertException.class);

			assertThrows(ResourceCreateException.class, () -> this.repository.create("::name::"));
		}
	}

	@Nested
	class Update {

		@InjectMocks
		private LocalAccountRepository repository;

		@Mock
		private Repository<AccountEntity> accountRepository;

		@Mock
		private LocalAccountRepositoryHelper repositoryHelper;

		@Test
		void given_input_then_update_entity() throws ResourceUpdateException, QueryExecuteException, ResourceNotAvailableException {
			when(this.accountRepository.update(any(), any())).thenReturn(1);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new AccountBuilder().build(2)));

			this.repository.update(FakeUuid.uuid(6), "::new-name::");

			verify(this.accountRepository).update(any(), eq(AccountEntity.class));
		}

		@Test
		void given_input_when_entity_update_fails_then_expect_error() throws QueryExecuteException {
			when(this.accountRepository.update(any(), eq(AccountEntity.class))).thenThrow(QueryExecuteException.class);

			assertThrows(ResourceUpdateException.class, () -> this.repository.update(FakeUuid.uuid(9), "::name::"));
		}

		@Test
		void given_input_when_entity_is_not_updated_then_expect_error() throws QueryExecuteException {
			when(this.accountRepository.update(any(), eq(AccountEntity.class))).thenReturn(0);

			assertThrows(
				ResourceNotAvailableException.class,
				() -> this.repository.update(FakeUuid.uuid(2), "::name::")
			);
		}

		@Test
		void given_input_when_entity_is_updated_then_load_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.accountRepository.update(any(), any())).thenReturn(2);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new AccountBuilder().build(5)));

			this.repository.update(FakeUuid.uuid(6), "::name::");

			verify(this.repositoryHelper).find(FakeUuid.uuid(6));
		}

		@Test
		void given_entity_when_account_is_ready_then_return_it() throws ResourceUpdateException, ResourceNotAvailableException, QueryExecuteException {
			when(this.accountRepository.update(any(), any())).thenReturn(4);
			when(this.repositoryHelper.find(any())).thenReturn(Optional.of(new AccountBuilder().build(2)));

			Account account = this.repository.update(FakeUuid.uuid(8), "::name::");

			assertEquals(new AccountBuilder().build(2), account);
		}

		@Test
		void given_update_when_entity_is_not_available_then_expect_error() throws QueryExecuteException {
			when(this.accountRepository.update(any(), any())).thenReturn(4);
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
		private LocalAccountRepository repository;

		@Mock
		private Repository<AccountEntity> accountRepository;

		@Test
		void given_input_then_find_how_many_accounts() {
			this.repository.isValid(FakeUuid.uuid(7));

			verify(this.accountRepository).count(any());
		}

		@Test
		void given_input_when_there_is_at_least_one_account_then_return_true() {
			when(this.accountRepository.count(any())).thenReturn(1L);

			assertTrue(this.repository.isValid(FakeUuid.uuid(3)));
		}

		@Test
		void given_input_when_there_is_not_accounts_available_then_return_false() {
			when(this.accountRepository.count(any())).thenReturn(0L);

			assertFalse(this.repository.isValid(FakeUuid.uuid(4)));
		}
	}

}