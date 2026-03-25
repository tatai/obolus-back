package es.tatai.obolus.back.application.controller.category;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import es.tatai.obolus.back.application.request.CategoryGroupOnRequest;
import es.tatai.obolus.back.application.request.CategoryGroupOnRequestDeserializer;
import es.tatai.obolus.back.application.validation.CategoryGroupIsAvailable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryUpdateRequest {

	@NotNull(message = "required")
	@Size(min = 1, max = 128, message = "length")
	@JsonProperty("name")
	private String name;

	@NotNull(message = "required")
	@CategoryGroupIsAvailable(message = "invalid", invalidMessage = "invalid")
	@JsonDeserialize(using = CategoryGroupOnRequestDeserializer.class)
	@JsonProperty("categoryGroupId")
	private CategoryGroupOnRequest categoryGroup;

	@NotNull(message = "required")
	@JsonProperty("expense")
	private Boolean expense;

}
