package es.tatai.obolus.back.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "category")
@Entity
@Data
@Accessors(chain = true)
public class CategoryEntity {

	@Id
	@GeneratedValue(generator = "UUID")
	@Column(name = "id", nullable = false, updatable = false)
	private UUID id;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "label", nullable = false)
	private String label;

	@Column(name = "category_group_id", nullable = false)
	private UUID categoryGroupId;

	@Column(name = "expense", nullable = false)
	private boolean expense;

	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;

}

