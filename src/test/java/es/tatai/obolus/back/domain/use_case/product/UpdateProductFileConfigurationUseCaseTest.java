package es.tatai.obolus.back.domain.use_case.product;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.exception.ResourceNotAvailableException;
import es.tatai.obolus.back.domain.exception.ResourceUpdateException;
import es.tatai.obolus.back.domain.model.ProductConfiguration;
import es.tatai.obolus.back.domain.model.ProductConfigurationBuilder;
import es.tatai.obolus.back.domain.model.ProjectFileConfiguration;
import es.tatai.obolus.back.domain.model.UpdateProductFileConfigurationInput;
import es.tatai.obolus.back.domain.model.UpdateProductFileConfigurationInputBuilder;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateProductFileConfigurationUseCaseTest {

	@InjectMocks
	private UpdateProductFileConfigurationUseCase useCase;

	@Mock
	private ProductRepository productRepository;

	@Test
	void given_csv_type_and_input_then_pass_provided_fields_to_repository() throws ResourceUpdateException, ResourceNotAvailableException {
		when(this.productRepository.updateConfiguration(
			any(),
			any(),
			any()
		)).thenReturn(new ProductConfigurationBuilder().build(3));

		this.useCase.execute(
			FakeUuid.uuid(5),
			"csv",
			new UpdateProductFileConfigurationInput(1, 2, 3, 4, ",", Optional.empty())
		);

		verify(this.productRepository).updateConfiguration(
			FakeUuid.uuid(5),
			"csv",
			new ProjectFileConfiguration(1, 2, 3, 4, ',', Optional.empty())
		);
	}

	@Test
	void given_xlsx_type_and_input_then_pass_default_separator_to_repository() throws ResourceUpdateException, ResourceNotAvailableException {
		when(this.productRepository.updateConfiguration(
			any(),
			any(),
			any()
		)).thenReturn(new ProductConfigurationBuilder().build(7));

		this.useCase.execute(
			FakeUuid.uuid(2),
			"xlsx",
			new UpdateProductFileConfigurationInput(6, 7, 8, 9, null, Optional.empty())
		);

		verify(this.productRepository).updateConfiguration(
			FakeUuid.uuid(2),
			"xlsx",
			new ProjectFileConfiguration(6, 7, 8, 9, ',', Optional.empty())
		);
	}

	@Test
	void given_type_and_input_when_configuration_is_updated_then_return_result() throws ResourceUpdateException, ResourceNotAvailableException {
		when(this.productRepository.updateConfiguration(
			any(),
			any(),
			any()
		)).thenReturn(new ProductConfigurationBuilder().build(4));

		ProductConfiguration result = this.useCase.execute(
			FakeUuid.uuid(8),
			"csv",
			new UpdateProductFileConfigurationInputBuilder().build(3)
		);

		assertEquals(new ProductConfigurationBuilder().build(4), result);
	}

	@Test
	void given_type_and_input_when_repository_throws_update_error_then_propagate_error() throws ResourceUpdateException, ResourceNotAvailableException {
		when(this.productRepository.updateConfiguration(any(), any(), any())).thenThrow(ResourceUpdateException.class);

		assertThrows(
			ResourceUpdateException.class,
			() -> this.useCase.execute(
				FakeUuid.uuid(6),
				"csv",
				new UpdateProductFileConfigurationInputBuilder().build(9)
			)
		);
	}

	@Test
	void given_type_and_input_when_product_is_not_available_then_propagate_error() throws ResourceUpdateException, ResourceNotAvailableException {
		when(this.productRepository.updateConfiguration(
			any(),
			any(),
			any()
		)).thenThrow(ResourceNotAvailableException.class);

		assertThrows(
			ResourceNotAvailableException.class,
			() -> this.useCase.execute(
				FakeUuid.uuid(1),
				"xlsx",
				new UpdateProductFileConfigurationInputBuilder().build(7)
			)
		);
	}

}
