package es.tatai.obolus.back.domain.service.transaction_extractor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AmountExtractorTest {

	@InjectMocks
	private AmountExtractor extractor;

	@Test
	void given_plain_number_then_return_amount() {
		assertEquals(Optional.of(BigDecimal.valueOf(5.23)), this.extractor.extract("5.23"));
		assertEquals(Optional.of(BigDecimal.valueOf(-4.274)), this.extractor.extract("-4.274"));
	}

	@Test
	void given_value_with_currency_symbol_then_return_amount() {
		assertEquals(Optional.of(new BigDecimal("12.50")), this.extractor.extract("12.50€"));
		assertEquals(Optional.of(new BigDecimal("-7.99")), this.extractor.extract("-$7.99"));
	}

	@Test
	void given_value_with_only_comma_as_decimal_separator_then_parse_value() {
		assertEquals(Optional.of(BigDecimal.valueOf(593.23)), this.extractor.extract("593,23"));
		assertEquals(Optional.of(BigDecimal.valueOf(-31.422)), this.extractor.extract("-31,422"));
	}

	@Test
	void given_value_with_dot_as_thousands_and_comma_as_decimal_separator_then_parse_value() {
		assertEquals(Optional.of(new BigDecimal("9123.87")), this.extractor.extract("9.123,87"));
		assertEquals(Optional.of(new BigDecimal("-1234.56")), this.extractor.extract("-1.234,56"));
	}

	@Test
	void given_value_with_comma_as_thousands_and_dot_as_decimal_separator_then_parse_value() {
		assertEquals(Optional.of(new BigDecimal("5230.45")), this.extractor.extract("5,230.45"));
		assertEquals(Optional.of(new BigDecimal("-2100.00")), this.extractor.extract("-2,100.00"));
	}

	@Test
	void given_value_when_it_is_not_parseable_then_return_empty() {
		assertEquals(Optional.empty(), this.extractor.extract("abc"));
	}

}
