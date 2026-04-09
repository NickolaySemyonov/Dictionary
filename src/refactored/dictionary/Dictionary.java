package refactored.dictionary;

import refactored.model.Language;
import refactored.model.OperationResult;

import java.util.Map;
import java.util.Set;

public interface Dictionary {
    OperationResult<String> get(String key);

    OperationResult<Set<Map.Entry<String, String>>> entrySet();

    OperationResult<Void> put(String key, String value);

    OperationResult<Void> delete(String key);

    Language getSourceLanguage();

    Language getTargetLanguage();

    default String getName(){
        return getSourceLanguage().getDisplayName()+"-"+getTargetLanguage().getDisplayName();
    }
}
