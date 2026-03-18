package es.tatai.obolus.back.domain.model;

import java.util.Optional;

public record NameTrainingSample(String text, String name, Optional<String> place) {
}
