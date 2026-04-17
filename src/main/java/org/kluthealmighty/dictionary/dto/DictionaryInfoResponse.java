package org.kluthealmighty.dictionary.dto;

import org.kluthealmighty.dictionary.model.Language;

public record DictionaryInfoResponse(
        Integer id,
        String name,
        String alias,
        Language sourceLanguage,
        Language targetLanguage
) {}