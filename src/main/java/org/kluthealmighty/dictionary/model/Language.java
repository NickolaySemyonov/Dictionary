package org.kluthealmighty.dictionary.model;

public enum Language {
    ENGLISH("English", "en", "^[a-zA-Z]+$"),
    RUSSIAN("Russian", "ru", "^[а-яА-ЯёЁ]+$"),
    FRENCH("French", "fr", "^[a-zA-ZÀ-ÿ]+$"),
    GERMAN("German", "ger","^[a-zA-ZäöüßÄÖÜ]+$"),
    SPANISH("Spanish","spa", "^[a-zA-ZñÑáéíóúüÁÉÍÓÚÜ]+$"),
    NUMERIC("Numeric","numeric", "^[0-9]+$");

    private final String displayName;
    private final String alias;
    private final String formatRegex;

    Language(String displayName, String alias, String formatRegex) {
        this.displayName = displayName;
        this.alias = alias;
        this.formatRegex = formatRegex;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getAlias() {
        return alias;
    }

    public String getFormatRegex() {
        return formatRegex;
    }

    public boolean isWordValid(String word) {
        return word != null && word.matches(formatRegex);
    }
}