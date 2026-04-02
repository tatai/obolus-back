package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;
import es.tatai.obolus.back.domain.model.Account;
import es.tatai.obolus.back.domain.model.Category;
import es.tatai.obolus.back.domain.model.CategoryGroup;
import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.domain.model.Product;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionResponseMapperTest {

	@Mock
	private MerchantRepository merchantRepository;
	@Mock
	private PlaceRepository placeRepository;
	@Mock
	private ProductRepository productRepository;
	@Mock
	private CategoryRepository categoryRepository;

	@InjectMocks
	private TransactionResponseMapper mapper;

	private static Transaction transaction() {
		return new Transaction(
			FakeUuid.uuid(7),
			FakeClock.date(3),
			"::text::",
			BigDecimal.valueOf(99.50),
			FakeUuid.uuid(1),
			Optional.of(FakeUuid.uuid(2)),
			FakeUuid.uuid(4),
			FakeUuid.uuid(5),
			"::hash::",
			FakeClock.dateTime(6),
			Optional.of("::comment::")
		);
	}

	private static Product stubProduct() {
		return new Product(
			FakeUuid.uuid(4),
			"::product::",
			new Account(FakeUuid.uuid(13), "::account::", FakeClock.dateTime(12)),
			FakeClock.dateTime(10)
		);
	}

	@Nested
	class Map {

		@Test
		void given_transaction_then_request_merchant() {
			when(merchantRepository.find(any())).thenReturn(Optional.of(new Merchant(
				FakeUuid.uuid(1),
				"::merchant::",
				"::label::",
				FakeClock.dateTime(8)
			)));
			when(placeRepository.find(any())).thenReturn(Optional.of(new Place(
				FakeUuid.uuid(2),
				"::place::",
				"::label::",
				FakeClock.dateTime(9)
			)));
			when(productRepository.find(any())).thenReturn(Optional.of(stubProduct()));
			when(categoryRepository.find(any())).thenReturn(Optional.of(new Category(
				FakeUuid.uuid(5),
				"::category::",
				"::label::",
				new CategoryGroup(FakeUuid.uuid(20), "::category-group::", FakeClock.dateTime(21)),
				true,
				FakeClock.dateTime(11)
			)));

			mapper.map(transaction());

			verify(merchantRepository).find(FakeUuid.uuid(1));
		}

		@Test
		void given_transaction_then_request_place() {
			when(merchantRepository.find(any())).thenReturn(Optional.of(new Merchant(
				FakeUuid.uuid(1),
				"::merchant::",
				"::label::",
				FakeClock.dateTime(8)
			)));
			when(placeRepository.find(any())).thenReturn(Optional.of(new Place(
				FakeUuid.uuid(2),
				"::place::",
				"::label::",
				FakeClock.dateTime(9)
			)));
			when(productRepository.find(any())).thenReturn(Optional.of(stubProduct()));
			when(categoryRepository.find(any())).thenReturn(Optional.of(new Category(
				FakeUuid.uuid(5),
				"::category::",
				"::label::",
				new CategoryGroup(FakeUuid.uuid(22), "::category-group::", FakeClock.dateTime(23)),
				true,
				FakeClock.dateTime(11)
			)));

			mapper.map(transaction());

			verify(placeRepository).find(FakeUuid.uuid(2));
		}

		@Test
		void given_transaction_then_request_product() {
			when(merchantRepository.find(any())).thenReturn(Optional.of(new Merchant(
				FakeUuid.uuid(1),
				"::merchant::",
				"::label::",
				FakeClock.dateTime(8)
			)));
			when(placeRepository.find(any())).thenReturn(Optional.of(new Place(
				FakeUuid.uuid(2),
				"::place::",
				"::label::",
				FakeClock.dateTime(9)
			)));
			when(productRepository.find(any())).thenReturn(Optional.of(stubProduct()));
			when(categoryRepository.find(any())).thenReturn(Optional.of(new Category(
				FakeUuid.uuid(5),
				"::category::",
				"::label::",
				new CategoryGroup(FakeUuid.uuid(24), "::category-group::", FakeClock.dateTime(25)),
				true,
				FakeClock.dateTime(11)
			)));

			mapper.map(transaction());

			verify(productRepository).find(FakeUuid.uuid(4));
		}

		@Test
		void given_transaction_then_request_category() {
			when(merchantRepository.find(any())).thenReturn(Optional.of(new Merchant(
				FakeUuid.uuid(1),
				"::merchant::",
				"::label::",
				FakeClock.dateTime(8)
			)));
			when(placeRepository.find(any())).thenReturn(Optional.of(new Place(
				FakeUuid.uuid(2),
				"::place::",
				"::label::",
				FakeClock.dateTime(9)
			)));
			when(productRepository.find(any())).thenReturn(Optional.of(stubProduct()));
			when(categoryRepository.find(any())).thenReturn(Optional.of(new Category(
				FakeUuid.uuid(5),
				"::category::",
				"::label::",
				new CategoryGroup(FakeUuid.uuid(26), "::category-group::", FakeClock.dateTime(27)),
				false,
				FakeClock.dateTime(11)
			)));

			mapper.map(transaction());

			verify(categoryRepository).find(FakeUuid.uuid(5));
		}

		@Test
		void given_transaction_then_map_values() {
			when(merchantRepository.find(any())).thenReturn(Optional.of(new Merchant(
				FakeUuid.uuid(1),
				"::merchant::",
				"::label::",
				FakeClock.dateTime(8)
			)));
			when(placeRepository.find(any())).thenReturn(Optional.of(new Place(
				FakeUuid.uuid(2),
				"::place::",
				"::label::",
				FakeClock.dateTime(9)
			)));
			when(productRepository.find(any())).thenReturn(Optional.of(stubProduct()));
			when(categoryRepository.find(any())).thenReturn(Optional.of(new Category(
				FakeUuid.uuid(5),
				"::category::",
				"::label::",
				new CategoryGroup(FakeUuid.uuid(14), "::category-group::", FakeClock.dateTime(15)),
				false,
				FakeClock.dateTime(11)
			)));

			TransactionResponse response = mapper.map(transaction());

			assertEquals(
				new TransactionResponse(
					FakeUuid.uuid(7),
					FakeClock.date(3),
					"::text::",
					BigDecimal.valueOf(99.50),
					new TransactionMerchantResponse(FakeUuid.uuid(1), "::merchant::"),
					Optional.of(new TransactionPlaceResponse(FakeUuid.uuid(2), "::place::")),
					new TransactionProductResponse(
						FakeUuid.uuid(4),
						"::product::",
						new TransactionAccountResponse(FakeUuid.uuid(13), "::account::")
					),
					new TransactionCategoryResponse(
						FakeUuid.uuid(5),
						"::category::",
						new TransactionCategoryGroupResponse(FakeUuid.uuid(14), "::category-group::")
					),
					Optional.of("::comment::")
				), response
			);
		}

	}

}
