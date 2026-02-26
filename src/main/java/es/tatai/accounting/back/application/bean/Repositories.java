package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.domain.repository.AccountRepository;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.repository.AccountMapper;
import es.tatai.accounting.back.infrastructure.repository.LocalAccountRepository;
import es.tatai.accounting.back.infrastructure.repository.LocalAccountRepositoryHelper;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class Repositories {

	@Bean
	public AccountRepository accountRepository(
		Repository<AccountEntity> accountEntityRepository,
		LocalAccountRepositoryHelper localAccountRepositoryHelper,
		AccountMapper accountMapper,
		Clock clock
	) {
		return new LocalAccountRepository(accountEntityRepository, localAccountRepositoryHelper, accountMapper, clock);
	}

	@Bean
	public Repository<AccountEntity> accountEntityRepository(EntityManager entityManager) {
		return new Repository<>(entityManager);
	}

	@Bean
	public LocalAccountRepositoryHelper localAccountRepositoryHelper(
		Repository<AccountEntity> accountEntityRepository,
		AccountMapper accountMapper
	) {
		return new LocalAccountRepositoryHelper(accountEntityRepository, accountMapper);
	}

}
