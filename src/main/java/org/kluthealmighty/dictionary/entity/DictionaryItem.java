package org.kluthealmighty.dictionary.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "dictionary_item", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"dictionary_id", "word", "translation"})
})
public class DictionaryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String word;

    @Column(nullable = false)
    private String translation;

    @ManyToOne
    @JoinColumn(name = "dictionary_id")
    private Dictionary dictionary;

    public DictionaryItem() {
    }

    public DictionaryItem(String word, String translation, Dictionary dictionary) {
        this.word = word;
        this.translation = translation;
        this.dictionary = dictionary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getTranslation() {
        return translation;
    }

    public void setTranslation(String translation) {
        this.translation = translation;
    }

    public Dictionary getDictionary() {
        return dictionary;
    }

    public void setDictionary(Dictionary dictionary) {
        this.dictionary = dictionary;
    }
}
