package es.tatai.obolus.back.domain.service.transaction_extractor;

import java.math.BigDecimal;
import java.util.Optional;

public class AmountExtractor {

	public Optional<BigDecimal> extract(String value) {
		try {
			String cleaned = value.replaceAll("[^0-9.,-]", "");
			return Optional.of(new BigDecimal(this.normalize(cleaned)));
		} catch(NumberFormatException e) {
			return Optional.empty();
		}
	}

	private String normalize(String value) {
		boolean hasComma = value.contains(",");
		boolean hasDot = value.contains(".");

		if(hasComma && hasDot) {
			int lastCommaIndex = value.lastIndexOf(",");
			int lastDotIndex = value.lastIndexOf(".");
			if(lastDotIndex > lastCommaIndex) {
				return value.replace(",", "");
			}
			else {
				return value.replace(".", "").replace(",", ".");
			}
		}
		else if(hasComma) {
			return value.replace(",", ".");
		}
		return value;
	}

}
