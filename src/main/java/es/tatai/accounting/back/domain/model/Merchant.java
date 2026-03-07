package es.tatai.accounting.back.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Merchant(UUID id, String name, String label, LocalDateTime createdAt) {

}
