package refactored;

import refactored.dictionary.Dictionary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryManager {
    private final Map<String, Dictionary> dictionariesMap;
    private String activeDictionary;


    public DictionaryManager(Dictionary... dictionaries) {
        if (dictionaries.length == 0)
            throw new RuntimeException("Can't initialize dictionary mgr (no dictionaries provided)");

        this.dictionariesMap = new HashMap<>();
        for (Dictionary dict : dictionaries) {
            this.dictionariesMap.put(dict.getName(), dict);
        }
        this.activeDictionary = dictionaries[0].getName();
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
