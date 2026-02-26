package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.infrastructure.repository.AccountMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Mappers {

	@Bean
	public AccountMapper accountMapper() {
		return new AccountMapper();
	}

}
