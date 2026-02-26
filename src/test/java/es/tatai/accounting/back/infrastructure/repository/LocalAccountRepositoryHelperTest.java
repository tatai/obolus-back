package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.FakeUuid;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.model.AccountBuilder;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntityBuilder;
import es.tatai.tools.database_query.Repository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalAccountRepositoryHelperTest {

	@InjectMocks
	private LocalAccountRepositoryHelper repositoryHelper;

	@Mock
	private Repository<AccountEntity> accountRepository;

	@Mock
	private AccountMapper accountMapper;

	@Test
	void given_input_then_load_entity() {
		this.repositoryHelper.find(FakeUuid.uuid(6));

		verify(this.accountRepository).fetchOne(any(), eq(AccountEntity.class));
	}

	@Test
	void given_id_when_entity_is_available_then_create_account() {
		when(this.accountRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new AccountEntityBuilder().build(7)));

		this.repositoryHelper.find(FakeUuid.uuid(3));

		verify(this.accountMapper).map(new AccountEntityBuilder().build(7));
	}

	@Test
	void given_entity_when_account_is_ready_then_return_it() {
		when(this.accountRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new AccountEntityBuilder().build(2)));
		when(this.accountMapper.map(any())).thenReturn(new AccountBuilder().build(4));

		Optional<Account> account = this.repositoryHelper.find(FakeUuid.uuid(8));

		assertEquals(Optional.of(new AccountBuilder().build(4)), account);
	}

	@Test
	void given_update_when_entity_is_not_available_then_return_empty() {
		assertEquals(Optional.empty(), this.repositoryHelper.find(FakeUuid.uuid(2)));
	}

}