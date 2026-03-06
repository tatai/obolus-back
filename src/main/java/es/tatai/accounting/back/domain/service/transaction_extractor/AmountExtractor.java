package es.tatai.accounting.back.domain.service.transaction_extractor;

import java.math.BigDecimal;
import java.util.Optional;

public class AmountExtractor {

	public Optional<BigDecimal> extract(String value) {
		try {
			return Optional.of(new BigDecimal(value.replace(",", ".")));
		} catch(NumberFormatException e) {
			return Optional.empty();
		}
	}

}
