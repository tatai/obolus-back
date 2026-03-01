package es.tatai.accounting.back.infrastructure.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class LocalLabelGeneratorTest {

	@InjectMocks
	private LocalLabelGenerator labelGenerator;

	@Test
	void given_null_input_then_return_empty() {
		assertEquals("", this.labelGenerator.generate(null));
	}

	@Test
	void given_blank_input_then_return_empty() {
		assertEquals("", this.labelGenerator.generate("   "));
	}

	@Test
	void given_simple_name_then_return_lowercase() {
		assertEquals("transporte", this.labelGenerator.generate("Transporte"));
	}

	@Test
	void given_name_with_spaces_then_replace_with_underscores() {
		assertEquals("transporte_publico", this.labelGenerator.generate("Transporte Público"));
	}

	@Test
	void given_name_with_accents_then_remove_them() {
		assertEquals("cafe", this.labelGenerator.generate("Café"));
	}

	@Test
	void given_name_with_ene_then_replace_with_n() {
		assertEquals("canon", this.labelGenerator.generate("Cañón"));
	}

	@Test
	void given_name_with_special_characters_then_remove_them() {
		assertEquals("cafe_te", this.labelGenerator.generate("Café & Té"));
	}

	@Test
	void given_name_with_numbers_then_keep_them() {
		assertEquals("ano_nuevo_2024", this.labelGenerator.generate("Año Nuevo 2024"));
	}

	@Test
	void given_name_with_slash_then_remove_it() {
		assertEquals("prestamohipoteca", this.labelGenerator.generate("Préstamo/Hipoteca"));
	}

	@Test
	void given_name_with_multiple_spaces_then_single_underscore() {
		assertEquals("multiple_spaces", this.labelGenerator.generate("Multiple   Spaces"));
	}

	@Test
	void given_name_with_leading_trailing_spaces_then_trim() {
		assertEquals("trimmed", this.labelGenerator.generate("  Trimmed  "));
	}

	@Test
	void given_name_with_german_eszett_then_replace_with_ss() {
		assertEquals("strasse", this.labelGenerator.generate("Straße"));
	}

	@Test
	void given_name_with_ae_ligature_then_replace() {
		assertEquals("aesthetics", this.labelGenerator.generate("Æsthetics"));
	}

	@Test
	void given_name_with_oe_ligature_then_replace() {
		assertEquals("oeuvre", this.labelGenerator.generate("Œuvre"));
	}

	@Test
	void given_name_with_danish_o_then_replace() {
		assertEquals("oslo", this.labelGenerator.generate("Øslo"));
	}

}

