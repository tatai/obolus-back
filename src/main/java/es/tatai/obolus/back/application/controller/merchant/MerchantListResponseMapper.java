package es.tatai.obolus.back.application.controller.merchant;

import es.tatai.obolus.back.domain.model.Merchant;
import es.tatai.obolus.back.domain.model.Page;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MerchantListResponseMapper {

	private final MerchantResponseMapper merchantResponseMapper;

	public MerchantListResponse map(Page<Merchant> page) {
		return new MerchantListResponse(
			page.items().stream().map(this.merchantResponseMapper::map).toList(),
			page.page(),
			page.totalPages(),
			page.totalItems()
		);
	}

}
