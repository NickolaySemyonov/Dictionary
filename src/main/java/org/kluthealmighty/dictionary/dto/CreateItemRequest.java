package org.kluthealmighty.dictionary.dto;

public record CreateItemRequest(
        String word,
        String translation
) {
}
