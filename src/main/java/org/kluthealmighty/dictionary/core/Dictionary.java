package org.kluthealmighty.dictionary.core;

import org.kluthealmighty.dictionary.model.Language;
import org.kluthealmighty.dictionary.model.OperationResult;

import java.util.Map;
import java.util.Set;

public interface Dictionary {
    OperationResult<String> get(String key);

    OperationResult<Set<Map.Entry<String, String>>> entrySet();

    OperationResult<Void> put(String key, String value);

    OperationResult<Void> delete(String key);

    Language getSourceLanguage();

    Language getTargetLanguage();

    default String getName(){
        return getSourceLanguage().getDisplayName()+"-"+getTargetLanguage().getDisplayName();
    }
}
