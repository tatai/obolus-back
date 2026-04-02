package es.tatai.obolus.back.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Category(
	UUID id,
	String name,
	String label,
	CategoryGroup categoryGroup,
	boolean expense,
	LocalDateTime createdAt
) {

}

