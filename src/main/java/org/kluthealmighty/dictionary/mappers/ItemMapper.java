package org.kluthealmighty.dictionary.mappers;

import org.kluthealmighty.dictionary.dto.ItemResponse;
import org.kluthealmighty.dictionary.entity.DictionaryItem;

import java.util.List;

public class ItemMapper {

    public static ItemResponse toItemResponse(DictionaryItem item) {
        return new ItemResponse(item.getId(), item.getWord(), item.getTranslation());
    }

    public static List<ItemResponse> toItemResponseList(List<DictionaryItem> items) {
        return items.stream()
                .map(ItemMapper::toItemResponse)
                .toList();
    }
}