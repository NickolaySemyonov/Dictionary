package refactored;

import refactored.dictionary.Dictionary;
import refactored.dictionary.HashMapDict;
import refactored.dictionary.PersistentDictionaryWrapper;
import refactored.model.Language;

public class Application {
    public static void main(String[] args) {

        Dictionary ruToEng = new PersistentDictionaryWrapper(
                new HashMapDict(Language.RUSSIAN, Language.ENGLISH, 5),
                "ru-en.txt"
        );
        Dictionary engToRu = new PersistentDictionaryWrapper(
                new HashMapDict(Language.ENGLISH, Language.RUSSIAN, 5),
                "en-ru.txt"
        );
        Dictionary numToRu = new PersistentDictionaryWrapper(
                new HashMapDict(Language.NUMERIC, Language.RUSSIAN, 5),
                "num-ru.txt"
        );

        DictionaryManager dictionaryManager = new DictionaryManager(ruToEng, engToRu, numToRu);
        ConsoleDictionary consoleDictionary = new ConsoleDictionary(dictionaryManager);
        consoleDictionary.start();
    }
}
