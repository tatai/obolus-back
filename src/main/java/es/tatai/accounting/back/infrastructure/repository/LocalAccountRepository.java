package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.exception.ResourceCreateException;
import es.tatai.accounting.back.domain.exception.ResourceNotAvailableException;
import es.tatai.accounting.back.domain.exception.ResourceUpdateException;
import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.domain.repository.AccountRepository;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity_;
import es.tatai.tools.database_query.Repository;
import es.tatai.tools.database_query.exception.QueryExecuteException;
import es.tatai.tools.database_query.exception.QueryInsertException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalAccountRepository implements AccountRepository {

	private final Repository<AccountEntity> accountRepository;
	private final LocalAccountRepositoryHelper localAccountRepositoryHelper;
	private final AccountMapper accountMapper;
	private final Clock clock;

	@Override
	public List<Account> findAll() {
		return this.accountRepository.execute(
			(CriteriaBuilder builder, CriteriaQuery<AccountEntity> query) -> {
				Root<AccountEntity> account = query.from(AccountEntity.class);

				query.orderBy(builder.asc(account.get(AccountEntity_.name)));
			},
			AccountEntity.class
		).stream().map(this.accountMapper::map).toList();
	}

	@Override
	public Optional<Account> find(UUID id) {
		return this.localAccountRepositoryHelper.find(id);
	}

	@Override
	public Account create(String name) throws ResourceCreateException {
		AccountEntity account;
		try {
			account = this.accountRepository.insert(
				new AccountEntity().setName(name).setCreatedAt(LocalDateTime.now(this.clock))
			);
		} catch(QueryInsertException e) {
			throw new ResourceCreateException(e);
		}

		return this.accountMapper.map(account);
	}

	@Override
	public Account update(UUID id, String name) throws ResourceUpdateException, ResourceNotAvailableException {
		int affectedRows;
		try {
			affectedRows = this.accountRepository.update(
				(CriteriaBuilder builder, CriteriaUpdate<AccountEntity> query) -> {
					Root<AccountEntity> account = query.from(AccountEntity.class);

					query.set(account.get(AccountEntity_.name), name)
						.where(builder.equal(account.get(AccountEntity_.id), id));
				},
				AccountEntity.class
			);
		} catch(QueryExecuteException e) {
			throw new ResourceUpdateException(e);
		}

		if(affectedRows == 0) {
			throw new ResourceNotAvailableException("Cannot update any account with id " + id);
		}

		return this.localAccountRepositoryHelper.find(id)
			.orElseThrow(() -> new ResourceNotAvailableException("Cannot load account with id " + id));
	}

	@Override
	public boolean isValid(UUID id) {
		return this.accountRepository.count(
			(CriteriaBuilder builder, CriteriaQuery<Long> query) -> {
				Root<AccountEntity> account = query.from(AccountEntity.class);

				query.select(builder.count(account)).where(builder.equal(account.get(AccountEntity_.id), id));
			}
		) > 0;
	}

}
