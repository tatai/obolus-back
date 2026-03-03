package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.application.request.ProductOnRequestDeserializer;
import es.tatai.accounting.back.domain.repository.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class Util {

	@Bean
	public Clock clock() {
		return Clock.systemUTC();
	}

	@Bean
	public ProductOnRequestDeserializer productOnRequestDeserializer(ProductRepository productRepository) {
		return new ProductOnRequestDeserializer(productRepository);
	}

}
