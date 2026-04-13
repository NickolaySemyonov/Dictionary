package org.kluthealmighty.dictionary.core;

import org.kluthealmighty.dictionary.model.OperationResult;

public interface Persistent {
    OperationResult<Void> saveToFile(String fileName);
    OperationResult<Void> readFromFile(String fileName);
}
