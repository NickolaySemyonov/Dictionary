package org.kluthealmighty.dictionary.dto;

import org.kluthealmighty.dictionary.model.Language;

public record CreateDictionaryRequest(
        Language sourceLanguage,
        Language targetLanguage
) {
}
