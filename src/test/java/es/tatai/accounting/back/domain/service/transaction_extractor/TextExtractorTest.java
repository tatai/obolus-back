package es.tatai.accounting.back.domain.service.transaction_extractor;

import es.tatai.accounting.back.domain.model.TabularRow;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TextExtractorTest {

	@InjectMocks
	private TextExtractor extractor;

	@Mock
	private TabularRow row;

	@Test
	void given_row_then_get_cell() {
		when(this.row.getCell(anyInt())).thenReturn("::value::");

		this.extractor.extract(this.row, 3);

		verify(this.row).getCell(3);
	}

	@Test
	void given_row_when_cell_is_not_available_then_expect_empty() {
		when(this.row.getCell(anyInt())).thenThrow(new IndexOutOfBoundsException());

		Optional<String> value = this.extractor.extract(this.row, 5);

		assertEquals(Optional.empty(), value);
	}

	@Test
	void given_row_when_cell_is_available_then_return_trimmed_value() {
		when(this.row.getCell(anyInt())).thenReturn("  ::value::  ");

		Optional<String> value = this.extractor.extract(this.row, 2);

		assertEquals(Optional.of("::value::"), value);
	}

}
