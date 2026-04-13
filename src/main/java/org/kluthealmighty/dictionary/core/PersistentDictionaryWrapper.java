package org.kluthealmighty.dictionary.core;

import org.kluthealmighty.dictionary.util.FileManager;
import org.kluthealmighty.dictionary.model.Language;
import org.kluthealmighty.dictionary.model.OperationResult;

import java.io.IOException;
import java.util.Map;
import java.util.Set;


public class PersistentDictionaryWrapper implements Dictionary, Persistent {

    private final Dictionary delegate;
    private final String fileName;

    public PersistentDictionaryWrapper(Dictionary delegate, String fileName) {
        this.delegate = delegate;
        this.fileName = fileName;
        readFromFile(fileName);
    }

    @Override
    public OperationResult<String> get(String key) {
        return delegate.get(key);
    }

    @Override
    public OperationResult<Set<Map.Entry<String, String>>> entrySet() {
        return delegate.entrySet();
    }

    @Override
    public OperationResult<Void> put(String key, String value) {
        var result = delegate.put(key, value);
        if (result.isSuccess()) {
            var fileOpResult = saveToFile(fileName);
            if (!fileOpResult.isSuccess()) return fileOpResult;
        }
        return result;
    }

    @Override
    public OperationResult<Void> delete(String key) {
        var result = delegate.delete(key);
        if (result.isSuccess()) {
            var fileOpResult = saveToFile(fileName);
            if (!fileOpResult.isSuccess()) return fileOpResult;
        }
        return result;
    }

    @Override
    public Language getSourceLanguage() {
        return delegate.getSourceLanguage();
    }

    @Override
    public Language getTargetLanguage() {
        return delegate.getTargetLanguage();
    }

    @Override
    public OperationResult<Void> saveToFile(String fileName) {
        try {
            FileManager.saveEntrySet(delegate.entrySet().getValue(), fileName);
        } catch (IOException e) {
            return OperationResult.failure("[IOError]: failed to save the entrySet to " + fileName);
        }
        return OperationResult.success();
    }

    @Override
    public OperationResult<Void> readFromFile(String fileName) {
        try {
            Map<String, String> loaded = FileManager.readMap(fileName);
            for (Map.Entry<String, String> entry : loaded.entrySet()) {
                delegate.put(entry.getKey(), entry.getValue());
            }
        } catch (IOException e) {
            return OperationResult.failure("[IOError]: failed to read the entrySet from " + fileName);
        }
        return OperationResult.success();
    }

    public String getFileName() {
        return fileName;
    }
}
