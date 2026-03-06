package es.tatai.accounting.back.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Table(name = "product")
@Entity
@Data
@Accessors(chain = true)
public class ProductEntity {

	@Id
	@GeneratedValue(generator = "UUID")
	@Column(name = "id", nullable = false, updatable = false)
	private UUID id;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "account_id", nullable = false)
	private UUID accountId;

	@Column(name = "file_type", nullable = false)
	private String fileType;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "file_configuration", nullable = false)
	private String fileConfiguration;

	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;

	public Optional<String> getFileType() {
		return Optional.ofNullable(this.fileType);
	}

	public Optional<String> getFileConfiguration() {
		return Optional.ofNullable(this.fileConfiguration);
	}

}
