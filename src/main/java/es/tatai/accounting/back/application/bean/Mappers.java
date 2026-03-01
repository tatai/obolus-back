package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.application.controller.account.AccountResponseMapper;
import es.tatai.accounting.back.application.controller.category_group.CategoryGroupResponseMapper;
import es.tatai.accounting.back.application.controller.product.ProductResponseMapper;
import es.tatai.accounting.back.infrastructure.repository.AccountMapper;
import es.tatai.accounting.back.infrastructure.repository.CategoryGroupMapper;
import es.tatai.accounting.back.infrastructure.repository.ProductMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Mappers {

	@Bean
	public AccountMapper accountMapper() {
		return new AccountMapper();
	}

	@Bean
	public ProductMapper productMapper(AccountMapper accountMapper) {
		return new ProductMapper(accountMapper);
	}

	@Bean
	public AccountResponseMapper accountResponseMapper() {
		return new AccountResponseMapper();
	}

	@Bean
	public ProductResponseMapper productResponseMapper(AccountResponseMapper accountResponseMapper) {
		return new ProductResponseMapper(accountResponseMapper);
	}

	@Bean
	public CategoryGroupMapper categoryGroupMapper() {
		return new CategoryGroupMapper();
	}

	@Bean
	public CategoryGroupResponseMapper categoryGroupResponseMapper() {
		return new CategoryGroupResponseMapper();
	}

}
