package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Account;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity_;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class LocalAccountRepositoryHelper {

	private final Repository<AccountEntity> accountRepository;
	private final AccountMapper accountMapper;

	public Optional<Account> find(UUID id) {
		return this.accountRepository.fetchOne(
				(CriteriaBuilder builder, CriteriaQuery<AccountEntity> query) -> {
					Root<AccountEntity> account = query.from(AccountEntity.class);

					query.where(builder.equal(account.get(AccountEntity_.id), id));
				},
				AccountEntity.class
			)
			.map(this.accountMapper::map);
	}

}
