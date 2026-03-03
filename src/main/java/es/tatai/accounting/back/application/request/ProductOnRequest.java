package es.tatai.accounting.back.application.request;

import es.tatai.accounting.back.domain.model.Product;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode
@ToString
public class ProductOnRequest {

	@Getter
	private final OnRequestStatus status;
	private final Product product;

	public static ProductOnRequest available(Product product) {
		return new ProductOnRequest(OnRequestStatus.AVAILABLE, product);
	}

	public static ProductOnRequest unavailable() {
		return new ProductOnRequest(OnRequestStatus.UNAVAILABLE, null);
	}

	public static ProductOnRequest invalid() {
		return new ProductOnRequest(OnRequestStatus.INVALID, null);
	}

	public static ProductOnRequest setNull() {
		return new ProductOnRequest(OnRequestStatus.NULL, null);
	}

	public Product get() {
		if(this.status != OnRequestStatus.AVAILABLE) {
			throw new IllegalStateException("Product is not available");
		}
		return product;
	}

}
