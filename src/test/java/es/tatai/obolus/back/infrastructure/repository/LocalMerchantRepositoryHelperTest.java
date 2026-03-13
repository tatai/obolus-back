package es.tatai.obolus.back.infrastructure.repository;

import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantBuilder;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntity;
import es.tatai.obolus.back.infrastructure.entity.MerchantEntityBuilder;
import es.tatai.tools.database_query.Repository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LocalMerchantRepositoryHelperTest {

	@Nested
	class FindByLabel {

		@InjectMocks
		private LocalMerchantRepositoryHelper repositoryHelper;

		@Mock
		private Repository<MerchantEntity> merchantRepository;

		@Mock
		private MerchantMapper merchantMapper;

		@Test
		void given_label_then_load_entity() {
			this.repositoryHelper.findByLabel("::label::");

			verify(this.merchantRepository).fetchOne(any(), eq(MerchantEntity.class));
		}

		@Test
		void given_label_when_entity_is_available_then_create_merchant() {
			when(this.merchantRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new MerchantEntityBuilder().build(5)));

			this.repositoryHelper.findByLabel("::label::");

			verify(this.merchantMapper).map(new MerchantEntityBuilder().build(5));
		}

		@Test
		void given_entity_when_merchant_is_ready_then_return_it() {
			when(this.merchantRepository.fetchOne(any(), any()))
				.thenReturn(Optional.of(new MerchantEntityBuilder().build(3)));
			when(this.merchantMapper.map(any())).thenReturn(new MerchantBuilder().build(9));

			Optional<Merchant> merchant = this.repositoryHelper.findByLabel("::label::");

			assertEquals(Optional.of(new MerchantBuilder().build(9)), merchant);
		}

		@Test
		void given_label_when_entity_is_not_available_then_return_empty() {
			assertEquals(Optional.empty(), this.repositoryHelper.findByLabel("::label::"));
		}

	}



	@InjectMocks
	private LocalMerchantRepositoryHelper repositoryHelper;

	@Mock
	private Repository<MerchantEntity> merchantRepository;

	@Mock
	private MerchantMapper merchantMapper;

	@Test
	void given_input_then_load_entity() {
		this.repositoryHelper.find(FakeUuid.uuid(6));

		verify(this.merchantRepository).fetchOne(any(), eq(MerchantEntity.class));
	}

	@Test
	void given_id_when_entity_is_available_then_create_merchant() {
		when(this.merchantRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new MerchantEntityBuilder().build(7)));

		this.repositoryHelper.find(FakeUuid.uuid(3));

		verify(this.merchantMapper).map(new MerchantEntityBuilder().build(7));
	}

	@Test
	void given_entity_when_merchant_is_ready_then_return_it() {
		when(this.merchantRepository.fetchOne(any(), any()))
			.thenReturn(Optional.of(new MerchantEntityBuilder().build(2)));
		when(this.merchantMapper.map(any())).thenReturn(new MerchantBuilder().build(4));

		Optional<Merchant> merchant = this.repositoryHelper.find(FakeUuid.uuid(8));

		assertEquals(Optional.of(new MerchantBuilder().build(4)), merchant);
	}

	@Test
	void given_update_when_entity_is_not_available_then_return_empty() {
		assertEquals(Optional.empty(), this.repositoryHelper.find(FakeUuid.uuid(2)));
	}

}
