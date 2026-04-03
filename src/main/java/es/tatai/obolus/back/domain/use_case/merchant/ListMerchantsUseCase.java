package es.tatai.obolus.back.domain.use_case.merchant;

import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.MerchantFilter;
import es.tatai.obolus.back.domain.model.Page;
import es.tatai.obolus.back.domain.repository.MerchantRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ListMerchantsUseCase {

	private final MerchantRepository merchantRepository;

	public Page<Merchant> execute(int page, int pageSize, MerchantFilter filter) {
		long totalItems = this.merchantRepository.count(filter);

		if(totalItems == 0) {
			return new Page<>(List.of(), page, 0, 0);
		}

		return new Page<>(
			this.merchantRepository.findAll(page, pageSize, filter),
			page,
			(int) Math.ceil((double) totalItems / pageSize),
			totalItems
		);
	}

}
