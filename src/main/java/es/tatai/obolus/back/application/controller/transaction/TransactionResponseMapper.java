package es.tatai.obolus.back.application.controller.transaction;

import es.tatai.obolus.back.domain.model.Place;
import es.tatai.obolus.back.domain.model.Transaction;
import es.tatai.obolus.back.domain.repository.CategoryRepository;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import es.tatai.obolus.back.domain.repository.PlaceRepository;
import es.tatai.obolus.back.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TransactionResponseMapper {

	private final MerchantRepository merchantRepository;
	private final PlaceRepository placeRepository;
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;

	public TransactionResponse map(Transaction transaction) {
		var merchant = merchantRepository.find(transaction.merchantId()).orElseThrow();
		var place = transaction.placeId().flatMap(placeRepository::find);
		var product = productRepository.find(transaction.productId()).orElseThrow();
		var category = categoryRepository.find(transaction.categoryId()).orElseThrow();

		return new TransactionResponse(
			transaction.id(),
			transaction.date(),
			transaction.text(),
			transaction.amount(),
			new TransactionMerchantResponse(merchant.id(), merchant.name()),
			place.map((Place foundPlace) -> new TransactionPlaceResponse(foundPlace.id(), foundPlace.name())),
			new TransactionProductResponse(
				product.id(),
				product.name(),
				new TransactionAccountResponse(product.account().id(), product.account().name())
			),
			new TransactionCategoryResponse(
				category.id(),
				category.name(),
				new TransactionCategoryGroupResponse(category.categoryGroup().id(), category.categoryGroup().name())
			),
			transaction.comment()
		);
	}

}
