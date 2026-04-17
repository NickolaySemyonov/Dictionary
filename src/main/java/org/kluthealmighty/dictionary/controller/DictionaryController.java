package org.kluthealmighty.dictionary.controller;

import org.kluthealmighty.dictionary.dto.CreateDictionaryRequest;
import org.kluthealmighty.dictionary.dto.DictionaryInfoResponse;
import org.kluthealmighty.dictionary.dto.DictionaryResponse;
import org.kluthealmighty.dictionary.service.DictionaryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dictionaries")
public class DictionaryController {

    private final DictionaryService dictionaryService;

    public DictionaryController(DictionaryService dictionaryService) {
        this.dictionaryService = dictionaryService;
    }

    @GetMapping
    public List<DictionaryInfoResponse> getDictionariesInfo() {
        return dictionaryService.getDictionariesInfo();
    }

    @GetMapping("/{dictId}")
    public DictionaryResponse getDictionaryById(@PathVariable Integer dictId) {
        return dictionaryService.getDictionaryById(dictId);
    }

    @PostMapping
    public DictionaryInfoResponse createDictionary(@RequestBody CreateDictionaryRequest request) {
        return dictionaryService.createDictionary(request);
    }

    @DeleteMapping("/{dictId}")
    public void deleteDictionary(@PathVariable Integer dictId) {
        dictionaryService.deleteDictionary(dictId);
    }

}
