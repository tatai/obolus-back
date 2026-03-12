package es.tatai.obolus.back.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Place(UUID id, String name, String label, LocalDateTime createdAt) {

}
