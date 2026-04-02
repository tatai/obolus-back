package es.tatai.obolus.back.application.validation;

import es.tatai.obolus.back.application.controller.product.ProductFileConfigurationRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidProductFileConfigurationValidatorTest {

	private Validator validator;

	@BeforeEach
	void setUp() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		this.validator = factory.getValidator();
	}

	@Test
	void given_null_file_type_then_valid() {
		ProductFileConfigurationRequest request = new ProductFileConfigurationRequest()
			.setStartRow(1)
			.setDateColumn(2)
			.setTextColumn(3)
			.setAmountColumn(4);

		Set<ConstraintViolation<ProductFileConfigurationRequest>> violations = this.validator.validate(request);

		assertTrue(violations.stream().noneMatch(
			(ConstraintViolation<ProductFileConfigurationRequest> violation) ->
				violation.getPropertyPath().toString().equals("separator")
		));
	}

	@Test
	void given_csv_with_valid_separator_then_valid() {
		ProductFileConfigurationRequest request = new ProductFileConfigurationRequest()
			.setFileType("csv")
			.setStartRow(3)
			.setDateColumn(4)
			.setTextColumn(5)
			.setAmountColumn(6)
			.setSeparator(",");

		Set<ConstraintViolation<ProductFileConfigurationRequest>> violations = this.validator.validate(request);

		assertTrue(violations.stream().noneMatch(
			(ConstraintViolation<ProductFileConfigurationRequest> violation) ->
				violation.getPropertyPath().toString().equals("separator")
		));
	}

	@Test
	void given_csv_with_null_separator_then_violation_on_separator_required() {
		ProductFileConfigurationRequest request = new ProductFileConfigurationRequest()
			.setFileType("csv")
			.setStartRow(6)
			.setDateColumn(7)
			.setTextColumn(8)
			.setAmountColumn(9);

		Set<ConstraintViolation<ProductFileConfigurationRequest>> violations = this.validator.validate(request);

		ConstraintViolation<ProductFileConfigurationRequest> violation = violations.stream()
			.filter((ConstraintViolation<ProductFileConfigurationRequest> v) -> v.getPropertyPath()
				.toString()
				.equals("separator"))
			.findFirst()
			.orElseThrow();
		assertEquals("required", violation.getMessage());
	}

	@Test
	void given_csv_with_two_char_separator_then_violation_on_separator_length() {
		ProductFileConfigurationRequest request = new ProductFileConfigurationRequest()
			.setFileType("csv")
			.setStartRow(7)
			.setDateColumn(8)
			.setTextColumn(9)
			.setAmountColumn(10)
			.setSeparator(";;");

		Set<ConstraintViolation<ProductFileConfigurationRequest>> violations = this.validator.validate(request);

		ConstraintViolation<ProductFileConfigurationRequest> violation = violations.stream()
			.filter((ConstraintViolation<ProductFileConfigurationRequest> v) -> v.getPropertyPath()
				.toString()
				.equals("separator"))
			.findFirst()
			.orElseThrow();
		assertEquals("length", violation.getMessage());
	}

	@Test
	void given_xlsx_with_null_separator_then_valid() {
		ProductFileConfigurationRequest request = new ProductFileConfigurationRequest()
			.setFileType("xlsx")
			.setStartRow(9)
			.setDateColumn(10)
			.setTextColumn(11)
			.setAmountColumn(12);

		Set<ConstraintViolation<ProductFileConfigurationRequest>> violations = this.validator.validate(request);

		assertTrue(violations.stream().noneMatch(
			(ConstraintViolation<ProductFileConfigurationRequest> violation) ->
				violation.getPropertyPath().toString().equals("separator")
		));
	}

}
