package es.tatai.obolus.back.domain.model;

import java.util.Optional;
import java.util.UUID;

public record TransactionNameGroup(String text, UUID merchantId, Optional<UUID> placeId) {
}
