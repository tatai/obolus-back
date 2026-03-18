package es.tatai.obolus.back.domain.model;

import java.util.UUID;

public record TransactionCategoryGroup(UUID merchantId, UUID categoryId) {
}
