package org.kluthealmighty.dictionary.model;

public enum Language {
    ENGLISH("English", "^[a-zA-Z]+$"),
    RUSSIAN("Russian", "^[а-яА-ЯёЁ]+$"),
    FRENCH("French", "^[a-zA-ZÀ-ÿ]+$"),
    GERMAN("German", "^[a-zA-ZäöüßÄÖÜ]+$"),
    SPANISH("Spanish", "^[a-zA-ZñÑáéíóúüÁÉÍÓÚÜ]+$"),
    NUMERIC("Numeric", "^[0-9]+$");

    private final String displayName;
    private final String formatRegex;

    Language(String displayName, String formatRegex) {
        this.displayName = displayName;
        this.formatRegex = formatRegex;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getFormatRegex() {
        return formatRegex;
    }

    public boolean isWordValid(String word) {
        return word != null && word.matches(formatRegex);
    }
}