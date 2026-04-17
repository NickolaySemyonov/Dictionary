package org.kluthealmighty.dictionary.controller;

import org.kluthealmighty.dictionary.dto.CreateItemRequest;
import org.kluthealmighty.dictionary.dto.ItemResponse;
import org.kluthealmighty.dictionary.dto.UpdateItemRequest;
import org.kluthealmighty.dictionary.service.ItemService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dictionaries/{dictId}/items")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public ItemResponse addItem(
            @PathVariable Integer dictId,
            @RequestBody CreateItemRequest request
    ) {
        return itemService.createItem(request, dictId);
    }

    @PutMapping("/{itemId}")
    public ItemResponse updateItem(
            @PathVariable Integer dictId,
            @PathVariable Long itemId,
            @RequestBody UpdateItemRequest request
    ) {
        return itemService.updateItem(itemId, request, dictId);
    }

    @DeleteMapping("/{itemId}")
    public void deleteItem(
            @PathVariable Long itemId
    ) {
        itemService.deleteItem(itemId);
    }

    @DeleteMapping
    public void deleteItemsOfWord(
            @PathVariable Integer dictId,
            @RequestParam String word
    ) {
        itemService.deleteItemsOfWord(word, dictId);
    }

}
