package org.kluthealmighty.dictionary.service;

import org.kluthealmighty.dictionary.core.Dictionary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class DictionaryManager {
    private final Map<String, Dictionary> dictionariesMap;
    private String activeDictionary;


    public DictionaryManager(List<Dictionary> dictionaries) {
        if (dictionaries.isEmpty())
            throw new RuntimeException("Can't initialize dictionary mgr (no dictionaries provided)");

        this.dictionariesMap = new HashMap<>();
        for (Dictionary dict : dictionaries) {
            this.dictionariesMap.put(dict.getName(), dict);
        }
        this.activeDictionary = dictionaries.getFirst().getName();
    }

    public Dictionary getActiveDictionary() {
        return dictionariesMap.get(activeDictionary);
    }

    public void setActiveDictionary(String dictName) {
        if (dictName != null && dictionariesMap.containsKey(dictName))
            activeDictionary = dictName;
    }

    public List<String> getDictionaryNames() {
        return new ArrayList<>(dictionariesMap.keySet());
    }

}
