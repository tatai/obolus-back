package es.tatai.accounting.back.application.controller.category;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.UUID;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryUpdateRequest {

	@NotNull(message = "required")
	@Size(min = 1, max = 128, message = "length")
	@JsonProperty("name")
	private String name;

	@NotNull(message = "required")
	@JsonProperty("categoryGroupId")
	private UUID categoryGroupId;

}

