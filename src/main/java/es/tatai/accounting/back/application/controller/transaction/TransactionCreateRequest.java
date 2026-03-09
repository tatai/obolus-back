package es.tatai.accounting.back.application.controller.transaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import es.tatai.accounting.back.application.validation.CategoryIdIsAvailable;
import es.tatai.accounting.back.application.validation.MerchantIdIsAvailable;
import es.tatai.accounting.back.application.validation.PlaceIdIsAvailable;
import es.tatai.accounting.back.application.validation.ProductIdIsAvailable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionCreateRequest {

	@NotNull(message = "required")
	@JsonProperty("date")
	private LocalDate date;

	@NotNull(message = "required")
	@Size(min = 1, max = 512, message = "length")
	@JsonProperty("text")
	private String text;

	@NotNull(message = "required")
	@JsonProperty("amount")
	private BigDecimal amount;

	@NotNull(message = "required")
	@MerchantIdIsAvailable
	@JsonProperty("merchantId")
	private UUID merchantId;

	@PlaceIdIsAvailable
	@JsonProperty("placeId")
	@Getter(AccessLevel.NONE)
	private UUID placeId;

	@NotNull(message = "required")
	@ProductIdIsAvailable
	@JsonProperty("productId")
	private UUID productId;

	@NotNull(message = "required")
	@CategoryIdIsAvailable
	@JsonProperty("categoryId")
	private UUID categoryId;

	public Optional<UUID> getPlaceId() {
		return Optional.ofNullable(this.placeId);
	}

}
