package org.kluthealmighty.dictionary.controller;

import org.kluthealmighty.dictionary.dto.ItemResponse;
import org.kluthealmighty.dictionary.service.ItemService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SearchController {

    private final ItemService itemService;

    public SearchController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/items/search")
    public List<ItemResponse> searchItems(
            @RequestParam String word,
            @RequestParam(defaultValue = "false") Boolean searchInTranslations,
            @RequestParam(required = false) Integer dictId
    ) {
        return itemService.searchItems(word, searchInTranslations, dictId);
    }

}
