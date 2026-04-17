package org.kluthealmighty.dictionary.service;

import org.kluthealmighty.dictionary.dto.CreateDictionaryRequest;
import org.kluthealmighty.dictionary.dto.DictionaryInfoResponse;
import org.kluthealmighty.dictionary.dto.DictionaryResponse;
import org.kluthealmighty.dictionary.entity.Dictionary;
import org.kluthealmighty.dictionary.mappers.DictionaryMapper;
import org.kluthealmighty.dictionary.model.Language;
import org.kluthealmighty.dictionary.repository.DictionaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.kluthealmighty.dictionary.mappers.DictionaryMapper.toDictionaryInfoResponse;
import static org.kluthealmighty.dictionary.mappers.DictionaryMapper.toDictionaryResponse;

@Service
public class DictionaryService {

    private final DictionaryRepository dictionaryRepository;

    public DictionaryService(DictionaryRepository dictionaryRepository) {
        this.dictionaryRepository = dictionaryRepository;
    }

    public DictionaryResponse getDictionaryById(Integer dictId) {
        Dictionary dictionary = dictionaryRepository.findById(dictId).orElseThrow();
        return toDictionaryResponse(dictionary);
    }

    public List<DictionaryInfoResponse> getDictionariesInfo() {
        return dictionaryRepository.findAll()
                .stream()
                .map(DictionaryMapper::toDictionaryInfoResponse)
                .toList();
    }

    public DictionaryInfoResponse createDictionary(CreateDictionaryRequest req) {
        if (req.sourceLanguage().equals(req.targetLanguage()))
            throw new IllegalArgumentException("source and target languages should be different");

        Dictionary newDictionary = new Dictionary(
                generateName(req.sourceLanguage(), req.targetLanguage()),
                generateAlias(req.sourceLanguage(), req.targetLanguage()),
                req.sourceLanguage(),
                req.targetLanguage()
        );
        Dictionary saved = dictionaryRepository.save(newDictionary);
        return toDictionaryInfoResponse(saved);
    }


    public void deleteDictionary(Integer dictId) {
        dictionaryRepository.deleteById(dictId);
    }

    private String generateName(Language sourceLang, Language targetLang) {
        return sourceLang.getDisplayName() + "-" + targetLang.getDisplayName();
    }

    private String generateAlias(Language sourceLang, Language targetLang) {
        return sourceLang.getAlias() + "-" + targetLang.getAlias();
    }
}
