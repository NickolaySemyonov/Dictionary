package org.kluthealmighty.dictionary.core;

import org.kluthealmighty.dictionary.model.Language;
import org.kluthealmighty.dictionary.model.OperationResult;

import java.util.*;


public class HashMapDict implements Dictionary {

    private final Language sourceLanguage;
    private final Language targetLanguage;
    private final Map<String, String> map;
    private final int maxWordLength;

    public HashMapDict(Language sourceLanguage, Language targetLanguage) {
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.map = new HashMap<>();
        this.maxWordLength = 20;
    }

    public HashMapDict(Language sourceLanguage, Language targetLanguage, int maxWordLength) {
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.map = new HashMap<>();
        this.maxWordLength = maxWordLength;
    }

    @Override
    public OperationResult<String> get(String key) {
        OperationResult<String> keyValidation = validateWord(key, sourceLanguage);
        if (!keyValidation.isSuccess()) return keyValidation;

        String result = map.get(key);
        if (result == null)
            return OperationResult.failure("Key isn't present in dictionary");
        return OperationResult.success(result);
    }

    /// returns a copy of the core entry set
    @Override
    public OperationResult<Set<Map.Entry<String, String>>> entrySet() {
        Map<String, String> copy = new HashMap<>(map);
        Set<Map.Entry<String, String>> entrySetCopy = copy.entrySet();
        return OperationResult.success(entrySetCopy);
    }

    @Override
    public OperationResult<Void> put(String key, String value) {
        OperationResult<Void> keyValidation = validateWord(key, sourceLanguage);
        if (!keyValidation.isSuccess()) return keyValidation;

        OperationResult<Void> valueValidation = validateWord(value, targetLanguage);
        if (!valueValidation.isSuccess()) return valueValidation;

        map.put(key, value);
        return OperationResult.success();
    }

    @Override
    public OperationResult<Void> delete(String key) {
        OperationResult<Void> keyValidation = validateWord(key, sourceLanguage);
        if (!keyValidation.isSuccess()) return keyValidation;

        String result = map.remove(key);
        if (result == null)
            return OperationResult.failure("Key isn't present in dictionary");
        return OperationResult.success();
    }

    @Override
    public Language getSourceLanguage() {
        return sourceLanguage;
    }

    @Override
    public Language getTargetLanguage() {
        return targetLanguage;
    }

    private <T> OperationResult<T> validateWord(String word, Language language) {

        String wordType = language.equals(sourceLanguage) ? "Key" : "Value";

        if (word == null)
            return OperationResult.failure(wordType + "can't' be null");

        if (word.isEmpty() || word.length() > maxWordLength)
            return OperationResult.failure(wordType + " length should be in range (1, " + maxWordLength + ")");

        if (!language.isWordValid(word))
            return OperationResult.failure("Invalid chars in " + wordType);

        return OperationResult.success();
    }

}
