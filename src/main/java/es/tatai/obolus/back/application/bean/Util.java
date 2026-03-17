package es.tatai.obolus.back.application.bean;

import com.fasterxml.jackson.databind.ObjectMapper;
import es.tatai.obolus.back.application.request.CategoryGroupOnRequestDeserializer;
import es.tatai.obolus.back.application.request.ProductOnRequestDeserializer;
import es.tatai.obolus.back.domain.repository.CategoryGroupRepository;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import es.tatai.obolus.back.domain.util.Base64Encoder;
import es.tatai.obolus.back.domain.util.JsonHydrator;
import es.tatai.obolus.back.domain.util.Sha256Hasher;
import es.tatai.obolus.back.infrastructure.util.JacksonJsonHydrator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.SecureRandom;
import java.time.Clock;
import java.util.Base64;
import java.util.Random;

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

	@Bean
	public CategoryGroupOnRequestDeserializer categoryGroupOnRequestDeserializer(CategoryGroupRepository categoryGroupRepository) {
		return new CategoryGroupOnRequestDeserializer(categoryGroupRepository);
	}

	@Bean
	public Base64Encoder base64Encoder() {
		return new Base64Encoder(Base64.getEncoder(), Base64.getDecoder());
	}

	@Bean
	public JsonHydrator jsonHydrator(ObjectMapper objectMapper) {
		return new JacksonJsonHydrator(objectMapper);
	}

	@Bean
	public Sha256Hasher sha256Hasher() {
		return new Sha256Hasher();
	}

	@Bean
	public Random random() {
		return new SecureRandom();
	}

}
