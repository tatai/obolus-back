package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Merchant;
import es.tatai.accounting.back.domain.repository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.Nullable;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class MerchantConverter implements Converter<String, Merchant> {

	private final MerchantRepository merchantRepository;

	@Nullable
	@Override
	public Merchant convert(String idAsString) {
		UUID id;
		try {
			id = UUID.fromString(idAsString);
		} catch(IllegalArgumentException exception) {
			throw new ResourceNotFoundByConverterException();
		}

		return this.merchantRepository.find(id).orElseThrow(ResourceNotFoundByConverterException::new);
	}

}
