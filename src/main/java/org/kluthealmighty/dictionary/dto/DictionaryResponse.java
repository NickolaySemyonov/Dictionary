package org.kluthealmighty.dictionary.dto;

import org.kluthealmighty.dictionary.model.Language;

import java.util.List;

public record DictionaryResponse(
        Integer id,
        String name,
        String alias,
        Language sourceLanguage,
        Language targetLanguage,
        List<ItemResponse> items
) {
}
