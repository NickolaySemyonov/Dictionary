package org.kluthealmighty.dictionary.config;

import org.kluthealmighty.dictionary.core.Dictionary;
import org.kluthealmighty.dictionary.core.HashMapDict;
import org.kluthealmighty.dictionary.core.PersistentDictionaryWrapper;
import org.kluthealmighty.dictionary.model.Language;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "org.kluthealmighty.dictionary")
public class AppConfig {
    @Bean
    @Qualifier("ruToEng")
    public Dictionary ruToEng() {
        return new PersistentDictionaryWrapper(
                new HashMapDict(Language.RUSSIAN, Language.ENGLISH, 5),
                "ru-en.txt"
        );
    }

    @Bean
    @Qualifier("engToRu")
    public Dictionary engToRu() {
        return new PersistentDictionaryWrapper(
                new HashMapDict(Language.ENGLISH, Language.RUSSIAN, 5),
                "en-ru.txt"
        );
    }

    @Bean
    @Qualifier("numToRu")
    public Dictionary numToRu() {
        return new PersistentDictionaryWrapper(
                new HashMapDict(Language.NUMERIC, Language.RUSSIAN, 5),
                "num-ru.txt"
        );
    }
}
