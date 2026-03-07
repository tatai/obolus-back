package es.tatai.accounting.back.application.configuration.converter;

import es.tatai.accounting.back.application.exception.ResourceNotFoundByConverterException;
import es.tatai.accounting.back.domain.model.Merchant;
import es.tatai.accounting.back.domain.model.MerchantBuilder;
import es.tatai.accounting.back.domain.repository.MerchantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MerchantConverterTest {

	@InjectMocks
	private MerchantConverter converter;

	@Mock
	private MerchantRepository merchantRepository;

	@Test
	void given_id_when_does_not_have_valid_format_then_expect_error() {
		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("::invalid-uuid::")
		);
	}

	@Test
	void given_id_then_load_resource() {
		when(this.merchantRepository.find(any())).thenReturn(Optional.of(new MerchantBuilder().build(5)));

		this.converter.convert("62c15373-566b-4807-a765-6a18ca966ca8");

		verify(this.merchantRepository).find(UUID.fromString("62c15373-566b-4807-a765-6a18ca966ca8"));
	}

	@Test
	void given_id_when_resource_is_available_then_return_it() {
		when(this.merchantRepository.find(any())).thenReturn(Optional.of(new MerchantBuilder().build(6)));

		Merchant merchant = this.converter.convert("cc1a9ce6-c709-40f5-a73f-34e66b285d47");

		assertEquals(new MerchantBuilder().build(6), merchant);
	}

	@Test
	void given_id_when_resource_is_not_available_then_expect_error() {
		when(this.merchantRepository.find(any())).thenReturn(Optional.empty());

		assertThrows(
			ResourceNotFoundByConverterException.class,
			() -> this.converter.convert("9f777f6d-063e-43c0-8298-1186df8e6b62")
		);
	}

}
