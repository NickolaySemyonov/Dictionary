package org.kluthealmighty.dictionary.service;

import org.kluthealmighty.dictionary.dto.CreateItemRequest;
import org.kluthealmighty.dictionary.dto.ItemResponse;
import org.kluthealmighty.dictionary.dto.UpdateItemRequest;
import org.kluthealmighty.dictionary.entity.Dictionary;
import org.kluthealmighty.dictionary.entity.DictionaryItem;
import org.kluthealmighty.dictionary.repository.DictionaryItemRepository;
import org.kluthealmighty.dictionary.repository.DictionaryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static org.kluthealmighty.dictionary.mappers.ItemMapper.toItemResponse;
import static org.kluthealmighty.dictionary.mappers.ItemMapper.toItemResponseList;

@Service
public class ItemService {

    private final DictionaryItemRepository itemRepository;
    private final DictionaryRepository dictionaryRepository;

    public ItemService(DictionaryItemRepository itemRepository, DictionaryRepository dictionaryRepository) {
        this.itemRepository = itemRepository;
        this.dictionaryRepository = dictionaryRepository;
    }


    public ItemResponse createItem(CreateItemRequest request, Integer dictId) {
        Dictionary dictionary = dictionaryRepository.findById(dictId).orElseThrow();

        if (!dictionary.getSourceLanguage().isWordValid(request.word()))
            throw new IllegalArgumentException("invalid word");
        if (!dictionary.getTargetLanguage().isWordValid(request.translation()))
            throw new IllegalArgumentException("invalid translation");

        DictionaryItem newItem = new DictionaryItem(
                request.word(),
                request.translation(),
                dictionary
        );
        DictionaryItem savedItem = itemRepository.save(newItem);
        return toItemResponse(savedItem);
    }


    public ItemResponse updateItem(Long itemId, UpdateItemRequest request, Integer dictId) {
        Dictionary dictionary = dictionaryRepository.findById(dictId).orElseThrow();
        DictionaryItem itemToUpdate = itemRepository.findById(itemId).orElseThrow();

        if (!dictionary.getSourceLanguage().isWordValid(request.word()))
            throw new IllegalArgumentException("invalid word");
        if (!dictionary.getTargetLanguage().isWordValid(request.translation()))
            throw new IllegalArgumentException("invalid translation");

        itemToUpdate.setWord(request.word());
        itemToUpdate.setTranslation(request.translation());

        DictionaryItem updatedItem = itemRepository.save(itemToUpdate);
        return toItemResponse(updatedItem);
    }


    public void deleteItem(Long itemId) {
        itemRepository.deleteById(itemId);
    }

    public void deleteItemsOfWord(String word, Integer dictId) {
        List<DictionaryItem> itemsToDelete = itemRepository.findByWordAndDictionaryId(word, dictId);
        itemRepository.deleteAll(itemsToDelete);
    }


    public List<ItemResponse> searchItems(String word, Boolean searchInTranslations, Integer dictId) {
        List<DictionaryItem> items;

        if (dictId != null) { //search in one dictionary
            if (searchInTranslations) {
                items = new ArrayList<>();
                items.addAll(itemRepository.findByWordAndDictionaryId(word, dictId));
                items.addAll(itemRepository.findByTranslationAndDictionaryId(word, dictId));
            } else {
                items = itemRepository.findByWordAndDictionaryId(word, dictId);
            }

        } else { //search in all dictionaries
            items = searchInTranslations
                    ? itemRepository.findByWordOrTranslation(word, word)
                    : itemRepository.findByWord(word);
        }
        return toItemResponseList(items);
    }
}
