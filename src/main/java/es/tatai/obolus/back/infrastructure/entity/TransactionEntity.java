package es.tatai.obolus.back.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Table(name = "transaction")
@Entity
@Data
@Accessors(chain = true)
public class TransactionEntity {

	@Id
	@GeneratedValue(generator = "UUID")
	@Column(name = "id", nullable = false, updatable = false)
	private UUID id;

	@Column(name = "date", nullable = false)
	private LocalDate date;

	@Column(name = "text", nullable = false)
	private String text;

	@Column(name = "amount", nullable = false, precision = 19, scale = 4)
	private BigDecimal amount;

	@Column(name = "merchant_id", nullable = false)
	private UUID merchantId;

	@Column(name = "place_id")
	@Getter(AccessLevel.NONE)
	private UUID placeId;

	@Column(name = "comment")
	@Getter(AccessLevel.NONE)
	private String comment;

	@Column(name = "product_id", nullable = false)
	private UUID productId;
	@Column(name = "category_id", nullable = false)
	private UUID categoryId;
	@Column(name = "hash", nullable = false)
	private String hash;
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;

	public Optional<UUID> getPlaceId() {
		return Optional.ofNullable(this.placeId);
	}

	public Optional<String> getComment() {
		return Optional.ofNullable(this.comment);
	}

}
