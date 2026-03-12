package es.tatai.obolus.back.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record CategoryGroup(UUID id, String name, LocalDateTime createdAt) {

}

