package org.kluthealmighty.dictionary.repository;

import org.kluthealmighty.dictionary.entity.DictionaryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DictionaryItemRepository extends JpaRepository<DictionaryItem, Long> {
    List<DictionaryItem> findByWord(String word);
    List<DictionaryItem> findByWordAndDictionaryId(String word, Integer dictId);
    List<DictionaryItem> findByWordOrTranslation(String word, String translation);
    List<DictionaryItem> findByWordOrTranslationAndDictionaryId(String word,String translation, Integer dictId);
}
