package org.kluthealmighty.dictionary.dto;

public record UpdateItemRequest(
        String word,
        String translation
) {
}
