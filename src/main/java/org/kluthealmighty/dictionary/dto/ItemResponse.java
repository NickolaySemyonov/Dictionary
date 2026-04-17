package org.kluthealmighty.dictionary.dto;

public record ItemResponse(
        Long id,
        String word,
        String translation
) {}