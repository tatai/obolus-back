package es.tatai.accounting.back.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Product(UUID id, String name, Account account, LocalDateTime createdAt) {

}

