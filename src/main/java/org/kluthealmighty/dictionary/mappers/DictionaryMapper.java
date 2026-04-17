package org.kluthealmighty.dictionary.mappers;

import org.kluthealmighty.dictionary.dto.DictionaryInfoResponse;
import org.kluthealmighty.dictionary.dto.DictionaryResponse;
import org.kluthealmighty.dictionary.dto.ItemResponse;
import org.kluthealmighty.dictionary.entity.Dictionary;

import static org.kluthealmighty.dictionary.mappers.ItemMapper.toItemResponse;

public class DictionaryMapper {
    public static DictionaryInfoResponse toDictionaryInfoResponse(Dictionary dictionary) {
        return new DictionaryInfoResponse(
                dictionary.getId(),
                dictionary.getName(),
                dictionary.getAlias(),
                dictionary.getSourceLanguage(),
                dictionary.getTargetLanguage()
        );
    }

    public static DictionaryResponse toDictionaryResponse(Dictionary dictionary){
        return new DictionaryResponse(
                dictionary.getId(),
                dictionary.getName(),
                dictionary.getAlias(),
                dictionary.getSourceLanguage(),
                dictionary.getTargetLanguage(),
                dictionary.getItems()
                        .stream()
                        .map(ItemMapper::toItemResponse)
                        .toList()
        );
    }

}
