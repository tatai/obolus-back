package es.tatai.obolus.back.application.request;

import es.tatai.obolus.back.domain.model.CategoryGroup;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode
@ToString
public class CategoryGroupOnRequest {

	@Getter
	private final OnRequestStatus status;
	private final CategoryGroup categoryGroup;

	public static CategoryGroupOnRequest available(CategoryGroup categoryGroup) {
		return new CategoryGroupOnRequest(OnRequestStatus.AVAILABLE, categoryGroup);
	}

	public static CategoryGroupOnRequest unavailable() {
		return new CategoryGroupOnRequest(OnRequestStatus.UNAVAILABLE, null);
	}

	public static CategoryGroupOnRequest invalid() {
		return new CategoryGroupOnRequest(OnRequestStatus.INVALID, null);
	}

	public static CategoryGroupOnRequest setNull() {
		return new CategoryGroupOnRequest(OnRequestStatus.NULL, null);
	}

	public CategoryGroup get() {
		if(this.status != OnRequestStatus.AVAILABLE) {
			throw new IllegalStateException("CategoryGroup is not available");
		}
		return categoryGroup;
	}

}
