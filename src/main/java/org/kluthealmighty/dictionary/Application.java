package org.kluthealmighty.dictionary;

import org.kluthealmighty.dictionary.config.AppConfig;
import org.kluthealmighty.dictionary.service.ConsoleDictionary;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            ConsoleDictionary consoleDictionary = context.getBean(ConsoleDictionary.class);
            consoleDictionary.start();
        }
    }
}
