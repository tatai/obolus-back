package es.tatai.accounting.back.domain.service.transaction_extractor;

import es.tatai.accounting.back.domain.model.TabularRow;

import java.util.Optional;

public class TextExtractor {

	public Optional<String> extract(TabularRow row, int column) {
		try {
			return Optional.of(row.getCell(column).trim());
		} catch(IndexOutOfBoundsException e) {
			return Optional.empty();
		}
	}
}
